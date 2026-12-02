@echo off
setlocal
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle was not found on PATH.
  echo Open this folder in Android Studio and use Build ^> Build Bundle(s) / APK(s) ^> Build APK(s).
  pause
  exit /b 1
)
if "%ANDROID_HOME%"=="" if "%ANDROID_SDK_ROOT%"=="" (
  echo Set ANDROID_HOME or ANDROID_SDK_ROOT to your Android SDK folder first.
  pause
  exit /b 1
)
gradle assembleDebug
if errorlevel 1 exit /b 1
echo.
echo APK created at app\build\outputs\apk\debug\app-debug.apk
pause
