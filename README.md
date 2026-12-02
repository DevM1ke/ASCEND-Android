# ASCEND Android project

ASCEND is a free, offline-first Android app for calisthenics progressions, daily habits, skincare, nutrition, and a subjective PSL-inspired appearance journal.

## Automatic APK build

Every push to `main` starts the GitHub Actions workflow **Build ASCEND Android APK**. You can also start it manually from the Actions tab using **Run workflow**.

When the workflow succeeds, open its run summary and download the `ASCEND-debug-APK` artifact. Extract the ZIP to get `app-debug.apk`, transfer it to your Android phone, and install it. You may need to allow installs from your browser or file manager.

## Build configuration

- Android Gradle Plugin 8.7.3
- Gradle 8.9 (installed by GitHub Actions)
- Java 17
- Android SDK 35
- Application ID: `com.ascend.app`
- Minimum Android: 6.0 (API 23)
- APK: debug build for testing and personal installation

## Features

- High-contrast black and neon-green interface
- Dashboard with circular progress gauges
- Front lever, planche and handstand progression ladders
- Hold / repetition logging and form confirmation before progression unlocks
- Calisthenics workout checklist
- Morning and evening skincare routines and acne-care information
- Six-category, self-assessed PSL-inspired presentation index and local history
- Hydration, sleep, nutrition and daily mission tracking

Progress is stored locally on the device in WebView local storage. No account, network access, subscription, or paywall is required. PSL-inspired scores are subjective personal journal ratings, not scientific attractiveness measurements.
