package com.ascend.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(Color.rgb(8, 12, 9));
        window.setNavigationBarColor(Color.rgb(11, 18, 13));
        window.getDecorView().setSystemUiVisibility(0);
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(8, 12, 9));
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("UTF-8");

        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient());
        setContentView(webView);
        loadCompressedApp();
    }

    private void loadCompressedApp() {
        try {
            String[] chunks = {
                "index-01.b64", "index-02.b64", "index-03.b64",
                "index-04.b64", "index-05.b64"
            };
            StringBuilder encoded = new StringBuilder();
            byte[] buffer = new byte[4096];
            for (String asset : chunks) {
                try (InputStream input = getAssets().open(asset)) {
                    int count;
                    while ((count = input.read(buffer)) != -1) {
                        encoded.append(new String(buffer, 0, count, "UTF-8"));
                    }
                }
            }

            byte[] compressed = Base64.decode(encoded.toString(), Base64.DEFAULT);
            ByteArrayOutputStream html = new ByteArrayOutputStream();
            try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(compressed))) {
                int count;
                while ((count = gzip.read(buffer)) != -1) html.write(buffer, 0, count);
            }
            webView.loadDataWithBaseURL(
                "file:///android_asset/",
                html.toString("UTF-8"),
                "text/html",
                "UTF-8",
                null
            );
        } catch (Exception error) {
            String message = "<html><body style='background:#080c09;color:white;font-family:sans-serif;padding:24px'><h2>ASCEND could not start</h2><p>Please reinstall the app or report this error.</p></body></html>";
            webView.loadDataWithBaseURL(null, message, "text/html", "UTF-8", null);
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override
    protected void onPause() {
        if (webView != null) webView.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webView != null) webView.onResume();
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.loadUrl("about:blank");
            webView.stopLoading();
            webView.setWebChromeClient(null);
            webView.setWebViewClient(null);
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
