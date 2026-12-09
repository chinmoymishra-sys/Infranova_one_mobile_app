# Implementation notes

How the code differs from [the blueprint](KMP_Clean_Architecture_Base_Project.md), and why.

## Versions

| Item | Used | Reason |
|---|---|---|
| Kotlin / Compose Multiplatform / Material3 | 2.5.0 / 1.12.2 / 1.9.0 | Blueprint pins. Compose 1.13.0 is available as an upgrade. |
| AGP / Gradle | 9.5.3 / 9.9.3 | Latest stable when the project was created. |
| Coil | 3.6.3 | 3.7.0 needs compileSdk 37.1. |
| Detekt | 1.23.8 | Latest stable; 2.x is still alpha. |
| Room | 2.8.5 | Room 2 has no web target; web uses in-memory storage. |

## Structure

- `UserEntity` / `UserDao` live in `core:database`, not `feature:auth`: Room needs every entity where
  the database is declared, and core cannot depend on a feature. Features see `UserCache` only.
- `User`, `Session` and `SessionProvider` live in `core:model`, so splash, home, profile and settings
  can use the session without depending on `feature:auth`.
- Routes live in `core:navigation` only (no second `Routes.kt` in `shared`).
- `.editorconfig` is at the repository root, where tools look for it.
- Platform services are interfaces bound by per-platform Koin modules.

## Before production

- **API hosts** in `core/config/build.gradle.kts` are `*.example.invalid` placeholders.
- **Fake backend:** `dev` builds accept any valid email and password. `staging` and `prod` call the API.
- **Desktop tokens:** the encryption key is stored next to the data. Use the OS credential store.
- **Web:** tokens are held in memory, so a reload signs the user out. Prefer HttpOnly cookies.
- **Web fonts:** for scripts Inter lacks (Hindi, Arabic), Compose downloads fallback fonts from
  `fonts.gstatic.com`. Account for this in CSP, offline and privacy requirements.
- **Translations** (es, hi, ar) were machine-written and need review by native speakers.
- **Stubs:** biometrics, file/image picker, runtime permissions, push, in-app review, remote config,
  analytics and crash reporting are interfaces with placeholder implementations.
- **Text fields** use the value-based Compose API, which is deprecated in favour of `TextFieldState`.
