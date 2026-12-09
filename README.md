# Infranova One

Kotlin Multiplatform app for **Android, iOS, Desktop and Web (Wasm)** with Compose Multiplatform and
Clean Architecture. See [the blueprint](docs/KMP_Clean_Architecture_Base_Project.md) and the
[implementation notes](docs/implementation-notes.md).

## Requirements

- JDK 21
- Android SDK 37 (set `sdk.dir` in `local.properties` or `ANDROID_HOME`)
- macOS with Xcode for iOS

## Run

| Target | Command |
|---|---|
| Android | `./gradlew :app:androidApp:installDebug` |
| Desktop | `./gradlew :app:desktopApp:run` |
| Web | `./gradlew :app:webApp:wasmJsBrowserDevelopmentRun` |
| iOS | open `app/iosApp/iosApp.xcodeproj` and run |

In `dev` builds, sign in with any valid email and a password.

## Check

```
./gradlew spotlessCheck detekt :quality:konsist:test desktopTest
```

`./gradlew spotlessApply` fixes formatting. `./gradlew koverHtmlReport` writes a coverage report.

## Environments

`-Papp.environment=dev|staging|prod` (default `dev`, set in `gradle.properties`).

## Layout

```
app/       platform entry points
shared/    composition root: App, DI, navigation
core/      shared building blocks (design system, localization, network, storage, ...)
feature/   one clean slice per feature: domain, data, presentation
quality/   Detekt config and architecture tests
```

## Add a feature

Copy the layout of `feature/auth`, then: add it to `settings.gradle.kts`, add its dependency in
`shared/build.gradle.kts`, register its Koin module in `shared/.../di/AppModule.kt`, add its nav graph
in `AppNavGraph.kt`, and add strings in every `values*` folder.

## Add a language

Add `core/localization/src/commonMain/composeResources/values-xx/strings.xml`, an `AppLanguage` entry
and a picker label, and list it in the iOS `Info.plist`.
