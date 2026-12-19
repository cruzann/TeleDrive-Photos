# TeleDrive Photos (Android) — source preview

Based on the supplied TeleDrive 1.8.1 source. The original license and attribution are retained. This is an independent app ID, `com.drdisagree.teledrive.photos`, which requires a fresh login and does not share the original app's local data or settings. It is not affiliated with Immich.

## Changes
- Photos is the primary screen; navigation exposes Photos, Search, Library, Files and Settings.
- Android system Photo Picker selects images and videos directly, with multiple selection. The document picker remains available for other files. Uploads use the existing import/transfer workflow.
- Compact photo grid, date headings, album access and two-column default album grid, with light/dark themes and a blue accent.
- The existing storage, login, playback, backup and encryption mechanisms are retained. Encryption remains opt-in; configure it and save its recovery key before uploading sensitive media. Link previews and upstream update checking default to off for new installations.
- Original folder-backed albums are retained, rather than adding a new many-to-many album system or local/cloud gallery merger. AI search, maps and facial recognition are not included.

## Build
Use JDK 21, Android SDK platform 37 (SDK licenses accepted), and an internet connection for Gradle 9.7.0 and dependency downloads. Set ANDROID_HOME to the SDK directory (or configure local.properties). From this directory on Linux/macOS:

```sh
chmod +x gradlew
./gradlew :android:testDebugUnitTest --no-daemon
./gradlew :android:assembleDebug -Pabi=arm64-v8a --no-daemon
```

The APK is produced under `android/build/outputs/apk/debug/` if compilation succeeds. The optional FFmpeg decoder used by the official release must be built separately as described by `.github/actions/build-ffmpeg-decoder/action.yml`; use `-PwithFfmpegDecoder` after the decoder is available in the local Maven repository.

Alternatively, in a private GitHub repository containing this source, manually run the workflow **TeleDrive Photos Android APK** from Actions. It runs unit tests, builds the original FFmpeg extension and uploads the debug APK as an artifact. A debug APK uses a debug signing key; keep a stable signing key for future updates. The workflow has not been executed in the current environment.

## Verification and limitations
Kotlin syntax and XML parsing, archive integrity, and source tree comparison were checked locally. The actual Gradle build was attempted but failed before compilation because `services.gradle.org` could not be resolved. No compiled or device-tested modified APK exists yet. The source is therefore a build candidate, not a verified release. The original APK is not included or represented as modified.
