# PROFESSOR

Native Android AI personal assistant built with Kotlin, Jetpack Compose, Hilt, and Material 3.

## Project website

Visit [Professor's project page](https://hackunkn0wn.github.io/Professor-Assistant/) for app information, development principles, current release downloads, and developer contact details. The latest published GitHub Release is loaded automatically. Publishing a release builds a debug APK and attaches it to the release for direct download from the site.

## Phase 0

Phase 0 establishes the project foundation:

- Android 8.0 minimum SDK (API 26)
- Jetpack Compose and Material 3 application shell
- Hilt application setup
- Central `FeatureRegistry` containing every planned feature
- Phase 0 features are `COMING_SOON` and cannot be used
- Debug build and unit-test baseline
- GitHub Actions workflow for tests and debug APK artifacts

No assistant action is implemented in Phase 0. The UI intentionally disables voice and emergency-stop controls until real implementations pass verification.

## Development

```bash
./gradlew test
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Security

Cloud provider credentials must be supplied outside the APK through the future secure backend integration. No API keys or keystores are stored in this repository.

Release signing is reserved for GitHub Actions secret configuration; keystores and passwords must not be committed.
