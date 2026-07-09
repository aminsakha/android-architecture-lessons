# Repository Guidelines

## Project Structure & Module Organization

This repository is a single-module Android application. The Gradle root contains `settings.gradle.kts`, `build.gradle.kts`, `gradle/libs.versions.toml`, and the Gradle wrapper. The app module lives in `app/`.

- Source code: `app/src/main/java/com/example/myapplication/`
- Compose theme files: `app/src/main/java/com/example/myapplication/ui/theme/`
- Android resources and assets: `app/src/main/res/`
- JVM unit tests: `app/src/test/java/com/example/myapplication/`
- Instrumented Android tests: `app/src/androidTest/java/com/example/myapplication/`
- App keep rules: `app/src/main/keepRules/rules.keep`

## Build, Test, and Development Commands

Use the Gradle wrapper from the repository root. In this workspace, prefix shell commands with `rtk`.

- `rtk ./gradlew :app:assembleDebug` builds a debug APK.
- `rtk ./gradlew :app:testDebugUnitTest` runs local JVM unit tests.
- `rtk ./gradlew :app:connectedDebugAndroidTest` runs instrumented tests on a connected emulator or device.
- `rtk ./gradlew :app:lintDebug` runs Android lint for the debug variant.
- `rtk ./gradlew clean` removes generated Gradle build output.

## Coding Style & Naming Conventions

Write Kotlin using standard Android/Kotlin conventions with 4-space indentation. Keep package names under `com.example.myapplication` unless the app namespace changes. Use `PascalCase` for classes, composables, and ViewModels, `camelCase` for functions and properties, and `UPPER_SNAKE_CASE` for constants. Prefer small, focused Compose functions and keep theme primitives in `ui/theme`. Manage dependency versions through `gradle/libs.versions.toml` instead of hardcoding versions in module build files.

## Testing Guidelines

Use JUnit for local tests in `app/src/test` and AndroidX/JUnit4 Compose or Espresso tests in `app/src/androidTest`. Name test classes after the behavior or class under test, for example `CalculatorViewModelTest`. Add local tests for pure Kotlin logic such as calculator operations and instrumented tests for Android framework or UI behavior. Run the relevant Gradle test task before opening a PR.

## Commit & Pull Request Guidelines

Git history is not available in this checkout, so use clear, imperative commit subjects such as `Add calculator operation tests` or `Fix Compose calculator layout`. Keep commits focused on one logical change. Pull requests should include a short summary, testing performed, linked issues when applicable, and screenshots or screen recordings for visible UI changes.

## Security & Configuration Tips

Do not commit secrets, signing keys, or machine-specific SDK paths. Keep local-only configuration in `local.properties`, which should remain untracked.

## Lesson Branch Workflow

This repository is primarily used for teaching Android architecture and related topics.

- Keep the `master` branch as a clean starter project (Hello World / minimal template).
- Every lesson or architecture topic must be developed on its own dedicated branch.
- Branch names should be descriptive, for example:
    - `lesson/simple-mvvm-calculator`
    - `lesson/mvi-counter`
    - `lesson/compose-state`
    - `lesson/room-introduction`
- Never mix multiple lessons into the same branch unless they intentionally build upon one another.

Whenever a new lesson branch is created:

1. Update the root `README.md`.
2. Add the new branch to the **Available Lessons** section.
3. Briefly describe:
    - The topic covered.
    - The concepts demonstrated.
    - Any prerequisites.
4. Keep the branch list in `README.md` synchronized with the repository so students can easily find each lesson.

The `README.md` should always reflect the current teaching roadmap.