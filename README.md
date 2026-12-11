# LaunchedEffect — Jetpack Compose Demo

[![Android CI](https://github.com/Naveen022004/LaunchedEffect/actions/workflows/android-ci.yml/badge.svg)](https://github.com/Naveen022004/LaunchedEffect/actions/workflows/android-ci.yml)

A small Android app that demonstrates how **`LaunchedEffect`** runs a coroutine when a composable enters the Composition and restarts it when its key changes.

## What this project demonstrates

- Launching a coroutine from a composable with `LaunchedEffect(userId)`.
- Restarting the effect when the selected user ID changes.
- Cancelling the previous effect when its key changes.
- Showing loading and result states in a Jetpack Compose UI.
- Applying a Material 3 theme with system-aware light/dark colors.
- Testing the result formatter and the main UI interaction.

> **Important:** This is a learning demo. The 1.5-second delay and user result are simulated; the app does not call a real API or server.

## App behavior

1. The screen starts with user **101**.
2. `LaunchedEffect(userId)` starts and displays a loading indicator.
3. After the simulated delay, the result for that user appears.
4. Selecting **User 102** changes the key. Compose cancels the previous effect coroutine and launches the effect again for user 102.

## Tech stack

| Technology | Purpose |
| --- | --- |
| Kotlin | Application language |
| Jetpack Compose | Declarative UI |
| Material 3 | UI components and theming |
| Kotlin Coroutines | Asynchronous effect and delay |
| Gradle Kotlin DSL | Build configuration |
| JUnit 4 | Local unit tests |
| Compose UI Test | Instrumented UI tests |

## Project structure

```text
LaunchedEffect/
├── .github/
│   └── workflows/
│       └── android-ci.yml
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/com/example/launchedeffect/
│       │   │   ├── MainActivity.kt
│       │   │   └── ui/theme/
│       │   └── AndroidManifest.xml
│       ├── test/                 # Local JVM tests
│       └── androidTest/          # Device/emulator UI tests
├── gradle/
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Run the app

### Requirements

- Android Studio with Android SDK Platform 35 installed.
- JDK 25 (the Gradle daemon JVM configured for this project).
- An Android emulator or a physical Android device running Android 7.0/API 24 or newer.

### Android Studio

1. Clone or download this repository.
2. Open the project root folder in Android Studio.
3. Allow Gradle to sync and install any missing SDK components.
4. Select the **app** run configuration.
5. Choose an emulator or connected Android device and press **Run**.

### Command line

On macOS/Linux:

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug
```

On Windows PowerShell:

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Tests and CI

Run local unit tests:

```bash
./gradlew testDebugUnitTest
```

Run Android lint:

```bash
./gradlew lintDebug
```

Run device/emulator UI tests (an emulator or connected device is required):

```bash
./gradlew connectedDebugAndroidTest
```

The GitHub Actions workflow runs unit tests, lint, debug APK assembly, release APK assembly, and release AAB generation on pushes and pull requests. Release outputs are unsigned because no signing credentials are stored in this repository.

## Screenshots

Screenshots are not committed yet. To add genuine screenshots:

1. Run the app on an emulator or device.
2. Capture the initial loading state and the completed result state.
3. Save the images under `docs/screenshots/`.
4. Reference them in this README using relative Markdown image paths.

Do not use mockups as screenshots of the running application.

## Learning note: when should you use LaunchedEffect?

Use `LaunchedEffect` for coroutine work that is tied to a composable's presence in the Composition and whose lifecycle should restart when its key changes. Use a stable, meaningful key. For work triggered directly by a user event, a callback or a state holder's coroutine scope may be more appropriate.

## License

No license has been added. Contact the repository owner before reusing this project.
