# PROFESSOR

Native Android AI personal assistant built with Kotlin, Jetpack Compose, Hilt, and Material 3.

## Project website

Visit [Professor's project page](https://hackunkn0wn.github.io/Professor-Assistant/) for app information, development principles, current release downloads, and developer contact details. The latest published GitHub Release is loaded automatically. Publishing a release builds a debug APK and attaches it to the release for direct download from the site.

## Phase 0

Phase 0 establishes the project foundation:

- Android 8.0 minimum SDK (API 26)
- Kotlin, Jetpack Compose, Material 3, Hilt, and package-based Clean Architecture
- Splash, onboarding, dashboard, voice, text chat, feature explorer, automation, history, permissions, privacy, settings, and about screens
- Central `FeatureRegistry` containing every planned feature
- Unfinished functionality is labeled from registry availability; the read-only permission overview is marked BETA
- On-device theme preference and onboarding state stored with DataStore
- Unit tests, Compose navigation tests, and an Android debug APK workflow

Voice capture, chat responses, Android control, automation, cloud AI, and emergency actions are not implemented. Their screens explain their status and do not simulate execution. No dangerous permissions are requested in this phase.

## Development

```bash
./gradlew test
./gradlew connectedDebugAndroidTest
./gradlew assembleDebug
```

Run `connectedDebugAndroidTest` with an Android emulator or device attached.
The debug APK is written to `app/build/outputs/apk/debug/`.

## Security

Cloud provider credentials must be supplied outside the APK through the future secure backend integration. No API keys or keystores are stored in this repository.

Release signing is reserved for GitHub Actions secret configuration; keystores and passwords must not be committed.
