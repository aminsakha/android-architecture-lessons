# Android Architecture Lessons

This repository is used for teaching Android architecture step by step. The `master` branch is intentionally kept minimal and clean, while each lesson branch focuses on one topic.

## Branches

- `master`: clean starter project
- `lesson/simple-mvvm-calculator`: simple MVVM calculator
- `lesson/mvi-calculator`: simple MVI calculator
- `lesson/compose-navigation`: type-safe Navigation Compose demo

## Current Branch: Compose Navigation

This branch demonstrates a beginner-friendly Navigation Compose setup using type-safe routes with `@Serializable`.

Concepts covered:

- `rememberNavController`
- `NavHost`
- `composable<T>()`
- `navController.navigate(...)`
- Passing a simple route parameter
- Separating navigation code from screen composables

## Running

Build the debug APK:

```bash
./gradlew :app:assembleDebug
```
