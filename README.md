# Android Architecture Lessons

This repository is used for teaching Android architecture step by step. The goal is to keep each lesson isolated so students can compare approaches without unrelated code getting in the way.

## Branches

- `master`: clean starter project
- `lesson/simple-mvvm-calculator`: simple MVVM calculator

## Repository Approach

The `master` branch is intentionally kept minimal and clean. Treat it as the default Hello World starter for new lessons.

Real teaching implementations live in separate branches. Each branch focuses on one architecture topic or implementation style, so students can switch branches and study one idea at a time.

## Current Branch: Simple MVVM Calculator

This branch demonstrates a beginner-friendly calculator app built with Jetpack Compose and a simple MVVM structure. It avoids Clean Architecture and extra abstractions so the core ideas stay easy to follow.

The app includes:

- A `ViewModel` that owns UI state and calculator actions
- A simple model enum: `CalculatorOperation`
- Compose `mutableStateOf` state for numbers, selected input, selected operation, and result
- A `SharedFlow` for one-time Toast events, such as divide-by-zero messages
- Screen/component separation with reusable UI components in `component`
- An on-screen keypad, so numbers are entered without system keyboard text fields

## Running the App

Build the debug APK:

```bash
./gradlew :app:assembleDebug
```

Run local unit tests:

```bash
./gradlew :app:testDebugUnitTest
```

Run instrumented tests on a connected device or emulator:

```bash
./gradlew :app:connectedDebugAndroidTest
```
