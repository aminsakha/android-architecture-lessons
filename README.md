# Android Architecture Lessons

This repository is used for teaching Android architecture step by step. The goal is to keep each lesson isolated so students can compare approaches without unrelated code getting in the way.

## Branches

- `master`: clean starter project
- `lesson/simple-mvvm-calculator`: simple MVVM calculator
- `lesson/mvi-calculator`: simple MVI calculator

## Repository Approach

The `master` branch is intentionally kept minimal and clean. Treat it as the default Hello World starter for new lessons.

Real teaching implementations live in separate branches. Each branch focuses on one architecture topic or implementation style, so students can switch branches and study one idea at a time.

## Current Branch: Simple MVI Calculator

This branch demonstrates a beginner-friendly calculator app built with Jetpack Compose and a simple MVI structure. It avoids Clean Architecture and extra abstractions so the core ideas stay easy to follow.

The app includes:

- A `ViewModel` that exposes `StateFlow<UiState>`
- A single `onAction(...)` entry point for user events
- A simple model enum: `CalculatorOperation`
- `UiAction` for screen events such as digit entry, operation selection, and calculation
- `SideEffect` with `SharedFlow` for one-time Toast events, such as divide-by-zero messages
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
