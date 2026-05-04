# MyAnimeList

A simple Android application to explore anime lists, built with Jetpack Compose and Material 3.

## Features
- Explore Anime lists.
- Detail view for each anime.
- Responsive UI with Material 3.
- Splash screen support.

## Prerequisites
- Android Studio Iguana or newer.
- JDK 17 or higher.
- Android SDK 24 (Min SDK) or higher.

## Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/your-username/MyAnimeList.git
cd MyAnimeList
```

### 2. Open in Android Studio
- Launch Android Studio.
- Select **Open** and navigate to the project root directory (`MyAnimeList`).
- Wait for Gradle to sync and download dependencies.

### 3. Run the App
- Connect an Android device via USB (with Developer Options enabled) or start an Emulator.
- Select the `app` configuration in the toolbar.
- Click the **Run** button (green arrow) or press `Shift + F10`.

## Build & Test
- **Build APK:** `Build > Build Bundle(s) / APK(s) > Build APK(s)`
- **Run Unit Tests:** Run `./gradlew test` in the terminal or use the IDE test runner.
- **Run Instrumented Tests:** Run `./gradlew connectedAndroidTest` or use the IDE test runner.

## Project Structure
- `app/src/main/java`: Kotlin source code and UI components.
- `app/src/main/res`: Android resources (drawables, mipmaps, strings).
- `app/build.gradle.kts`: App-level dependency and build configuration.

## Technologies Used
- **Jetpack Compose**: Modern toolkit for building native UI.
- **Material 3**: Latest version of Google's open-source design system.
- **Navigation Compose**: Navigation between composables.
- **ViewModel**: Manage UI-related data in a lifecycle-conscious way.
- **Splash Screen API**: Standardized splash screen for all Android devices.
