# Android Architecture Lessons

This repository is used for teaching Android architecture step by step. The `master` branch is intentionally kept minimal and clean, while each lesson branch focuses on one topic.

## Available Lessons

- `master`: clean starter project
- `lesson/simple-mvvm-calculator`: simple MVVM calculator
- `lesson/mvi-calculator`: simple MVI calculator
- `lesson/compose-navigation`: type-safe Navigation Compose demo
- `lesson/repository-random-users`: Repository pattern with a Random User list

## Current Branch: Repository Random Users

This branch demonstrates a beginner-friendly Repository pattern setup in a Jetpack Compose app.

Concepts covered:

- Loading data from a remote API with Retrofit and Gson
- Displaying remote images with Coil Compose
- Keeping network access inside a repository
- Exposing screen state with `StateFlow`
- Collecting UI state with `collectAsStateWithLifecycle()`
- Showing loading, success, error, and retry states

Architecture:

```text
UsersScreen -> UsersViewModel -> UsersRepository -> UsersApi
```

Prerequisites:

- Basic Kotlin classes and data classes
- Basic Jetpack Compose composables
- Basic ViewModel understanding

## Running

Build the debug APK:

```bash
./gradlew :app:assembleDebug
```
