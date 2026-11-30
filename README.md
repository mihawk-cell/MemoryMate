# MemoryMate - CP3406 Assessment 3

## Overview
MemoryMate is an educational Android application designed for primary and secondary school students (ages 10-14). The app aims to support vocabulary acquisition and cognitive memory retention through a clean, engaging interface. 

## Core Features
- **Landing Page:** Entry point with clear navigation to core features.
- **Activity Screen:** The main learning interaction screen (currently set up with placeholder UI for future memory-matching implementation).
- **Statistics Screen:** Displays user progress, including high score and games played.
- **Settings Screen:** Allows users to adjust preferences (e.g., sound).

## Technical Implementation
- **UI Framework:** Built using Jetpack Compose and Material Design 3.
- **Navigation:** Implemented with Navigation Compose for a seamless single-activity architecture.
- **Architecture:** Follows the MVVM pattern using ViewModels and a Repository pattern.
- **Local Database:** Uses Room Database to store and fetch persistent user statistics (high scores).
- **Dependency Injection:** Utilizes Dagger Hilt for managing dependencies.
- **Networking:** Retrofit is integrated to fetch word definitions from a public Dictionary API (dictionaryapi.dev).
- **Testing:** Includes basic unit testing for data model validation.

## Ethical Design Decisions (Inspired by Assessment 2)
As a developer, I applied the ACS Code of Ethics to ensure this app is safe for children:
1. **Privacy First:** The app does not collect personal data. All game statistics are stored locally using Room. There are no tracking or advertising SDKs.
2. **No Dark Patterns:** The app features equal-weight choices and transparent settings, avoiding manipulative engagement loops.
3. **Inclusivity:** The UI is built with Material Design components to support accessibility (clear contrast, scalable text).

## How to Build and Run
1. Clone the repository.
2. Open the project in Android Studio (tested with Android Studio Koala or newer).
3. Sync the Gradle files (requires Java 17 or 21).
4. Run the `app` module on an Android emulator or physical device.

## Development Challenges
During development, significant time was spent resolving environment configuration conflicts (specifically Java 25 vs. Gradle 8.14 compatibility). The project was successfully stabilized by upgrading to Gradle 9.6 and aligning the AGP and Kotlin versions.
