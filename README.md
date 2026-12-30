# Quest Developer Settings Opener

A minimal Android launcher app that opens `com.android.settings/.DevelopmentSettings` on Meta Quest.

## Build

Open this folder in Android Studio and build the `app` debug variant, or use Gradle with JDK 17+ and Android SDK Platform 35 installed:

```sh
gradle assembleDebug
```

The APK will be written to `app/build/outputs/apk/debug/app-debug.apk`. Install it on the Quest with SideQuest or `adb install -r app/build/outputs/apk/debug/app-debug.apk`.

## Build with GitHub Actions

Push this project to a GitHub repository. The `Build Quest Settings Opener APK` workflow runs on each push, or can be started manually from the repository's **Actions** tab. Download the `quest-dev-settings-opener` artifact from the completed run to get `app-debug.apk`.

The Quest firmware must expose the requested settings activity. If it blocks access, the app shows a message instead of crashing.