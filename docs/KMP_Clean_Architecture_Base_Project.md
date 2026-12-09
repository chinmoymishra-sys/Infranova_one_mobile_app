# Kotlin Multiplatform – Clean Architecture Base Project

A production-ready blueprint for one KMP codebase targeting **Android, iOS, Desktop (JVM) and Web (Wasm)** with Compose Multiplatform, Clean Architecture, a design system (theme + predefined Text/Image components), multi-language support and the extension points you will need later.

---

## 1. Tech baseline (verified December 2026)

| Item | Version | Note |
|---|---|---|
| Kotlin | **2.5.0** | Released Dec 2, 2026 (Kotlin/Wasm is Stable) |
| Compose Multiplatform | **1.12.2** | Based on Jetpack Compose 1.12 |
| Android Gradle Plugin | **9.1.2 or newer** | Compose 1.12 needs compileSdk 37, which needs AGP ≥ 9.1.2 |
| Gradle | latest compatible with AGP 9.x | Check the AGP release notes |
| Xcode | latest stable | For the iOS target |
| JDK | 21 | |

> **AGP 9 rule:** the `kotlin-multiplatform` plugin can no longer live in the same module as `com.android.application`. That is why the Android app is its own module (`app/androidApp`) and shared modules use the `com.android.kotlin.multiplatform.library` plugin. This structure already follows that rule.

> Library versions other than the three above change often. Set them from each library's release page when you create the project (see section 8).

---

## 2. Architecture overview

```
┌────────────────────────── Presentation ──────────────────────────┐
│  Screen (Compose) ─► ViewModel (UiState / UiEvent / UiEffect)      │
└───────────────────────────────┬────────────────────────────────────┘
                                │ calls
┌───────────────────────────────▼────────────────────────────────────┐
│                             Domain                                  │
│  UseCase  ─►  Repository (interface)  ◄─  Model (pure Kotlin)       │
└───────────────────────────────▲────────────────────────────────────┘
                                │ implements
┌───────────────────────────────┴────────────────────────────────────┐
│                               Data                                  │
│  RepositoryImpl ─► RemoteDataSource (Ktor) / LocalDataSource (Room) │
│  DTO / Entity ◄─► Mapper ◄─► Domain Model                           │
└─────────────────────────────────────────────────────────────────────┘
```

**Dependency rule:** `presentation → domain ← data`. Domain depends on nothing (no Ktor, Room, Compose or Koin). Data and presentation never depend on each other. Features never depend on other features; shared things go into `core`.

---

## 3. Complete folder structure

```
MyKmpApp/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/
│   ├── libs.versions.toml                 # single version catalog
│   └── wrapper/
├── build-logic/                           # convention plugins (no copy-paste Gradle)
│   ├── settings.gradle.kts
│   └── convention/
│       ├── build.gradle.kts
│       └── src/main/kotlin/
│           ├── KmpLibraryConventionPlugin.kt      # app.kmp.library
│           ├── KmpComposeConventionPlugin.kt      # app.kmp.compose
│           ├── KmpFeatureConventionPlugin.kt      # app.kmp.feature (adds domain/data/ui deps)
│           ├── KmpRoomConventionPlugin.kt         # app.kmp.room
│           ├── DetektConventionPlugin.kt
│           └── KoverConventionPlugin.kt
│
├── app/                                   # thin platform entry points only
│   ├── androidApp/
│   │   ├── build.gradle.kts               # com.android.application
│   │   └── src/main/
│   │       ├── AndroidManifest.xml
│   │       ├── kotlin/com/example/app/
│   │       │   ├── MainActivity.kt
│   │       │   └── MyApplication.kt       # starts Koin, logger, crash reporter
│   │       └── res/                       # launcher icons, splash, network_security_config
│   ├── iosApp/
│   │   ├── iosApp.xcodeproj
│   │   └── iosApp/
│   │       ├── iOSApp.swift               # calls initKoin()
│   │       ├── ContentView.swift          # hosts MainViewController
│   │       └── Info.plist
│   ├── desktopApp/
│   │   ├── build.gradle.kts
│   │   └── src/main/kotlin/main.kt        # application { Window { App() } }
│   └── webApp/
│       ├── build.gradle.kts               # wasmJs target
│       └── src/wasmJsMain/
│           ├── kotlin/main.kt             # ComposeViewport { App() }
│           └── resources/index.html
│
├── shared/                                # umbrella module = app composition root
│   ├── build.gradle.kts
│   └── src/
│       ├── commonMain/kotlin/com/example/shared/
│       │   ├── App.kt                     # AppTheme + Localization + NavHost
│       │   ├── di/
│       │   │   ├── AppModule.kt           # collects all Koin modules
│       │   │   └── KoinInitializer.kt     # initKoin(platformModule)
│       │   ├── navigation/
│       │   │   ├── AppNavGraph.kt
│       │   │   ├── Routes.kt              # @Serializable type-safe routes
│       │   │   └── DeepLinks.kt
│       │   └── state/
│       │       └── AppViewModel.kt        # theme mode, language, session, force update
│       ├── androidMain/kotlin/.../        # MainViewController equivalent, Android Koin module
│       ├── iosMain/kotlin/.../MainViewController.kt
│       ├── desktopMain/kotlin/...
│       └── wasmJsMain/kotlin/...
│
├── core/
│   ├── common/                            # pure Kotlin helpers, no UI
│   │   └── src/commonMain/kotlin/.../common/
│   │       ├── result/        AppResult.kt, DataError.kt, ErrorMapper.kt
│   │       ├── dispatcher/    DispatcherProvider.kt
│   │       ├── extensions/    StringExt.kt, FlowExt.kt, DateExt.kt
│   │       ├── logger/        AppLogger.kt            # Kermit wrapper
│   │       ├── validation/    Validators.kt           # email, phone, password
│   │       └── util/          UuidGenerator.kt, Clock provider
│   │
│   ├── model/                             # shared domain-level models (User, Pagination ...)
│   │
│   ├── network/
│   │   └── src/
│   │       ├── commonMain/kotlin/.../network/
│   │       │   ├── HttpClientFactory.kt          # Ktor setup
│   │       │   ├── ApiEndpoints.kt
│   │       │   ├── interceptor/   AuthPlugin.kt, LoggingPlugin.kt, LocalePlugin.kt
│   │       │   ├── safeCall.kt                   # exception → DataError mapping
│   │       │   ├── dto/           ApiResponse.kt, ErrorDto.kt
│   │       │   └── connectivity/  ConnectivityObserver.kt   # expect/actual
│   │       ├── androidMain/       # OkHttp engine + ConnectivityManager
│   │       ├── iosMain/           # Darwin engine + NWPathMonitor
│   │       ├── desktopMain/       # CIO/OkHttp engine
│   │       └── wasmJsMain/        # Js engine
│   │
│   ├── database/
│   │   └── src/
│   │       ├── commonMain/kotlin/.../database/
│   │       │   ├── AppDatabase.kt                # Room KMP
│   │       │   ├── dao/  entity/  converter/
│   │       │   └── DatabaseBuilder.kt            # expect
│   │       ├── androidMain/  iosMain/  desktopMain/   # actual builders (bundled SQLite driver)
│   │       └── schemas/                          # exported Room schemas
│   │
│   ├── datastore/                         # key-value prefs (theme, language, onboarding, tokens)
│   │   └── src/commonMain/kotlin/.../datastore/
│   │       ├── AppPreferences.kt
│   │       ├── PreferenceKeys.kt
│   │       └── DataStoreFactory.kt           # expect/actual path provider
│   │
│   ├── security/                          # secure token storage
│   │   └── src/{commonMain,androidMain,iosMain,desktopMain}/   # Keystore / Keychain actuals
│   │
│   ├── designsystem/                      # ★ theme + predefined custom elements
│   │   └── src/
│   │       ├── commonMain/kotlin/.../designsystem/
│   │       │   ├── theme/
│   │       │   │   ├── AppTheme.kt               # root composable
│   │       │   │   ├── Color.kt                  # light/dark ColorScheme + extra colors
│   │       │   │   ├── Typography.kt             # type scale + custom fonts
│   │       │   │   ├── Shape.kt
│   │       │   │   ├── Spacing.kt                # 4/8/12/16/24/32 tokens
│   │       │   │   ├── Elevation.kt
│   │       │   │   ├── ThemeMode.kt              # LIGHT | DARK | SYSTEM
│   │       │   │   └── DynamicColor.kt           # expect/actual (Android 12+)
│   │       │   ├── components/
│   │       │   │   ├── text/       AppText.kt, AppHeadline.kt, AppBodyText.kt, AppClickableText.kt, AppRichText.kt
│   │       │   │   ├── image/      AppImage.kt, AppAvatar.kt, AppIcon.kt, ImagePlaceholder.kt
│   │       │   │   ├── button/     AppButton.kt, AppOutlinedButton.kt, AppTextButton.kt, AppIconButton.kt
│   │       │   │   ├── input/      AppTextField.kt, AppPasswordField.kt, AppSearchBar.kt, AppOtpField.kt
│   │       │   │   ├── feedback/   AppDialog.kt, AppSnackbar.kt, AppToast.kt, LoadingIndicator.kt, ShimmerBox.kt
│   │       │   │   ├── layout/     AppScaffold.kt, AppTopBar.kt, AppBottomBar.kt, AppCard.kt, AppDivider.kt
│   │       │   │   └── state/      EmptyState.kt, ErrorState.kt, FullScreenLoader.kt
│   │       │   ├── adaptive/       WindowSizeClass.kt, AdaptiveLayout.kt     # phone/tablet/desktop
│   │       │   └── modifier/       Modifiers.kt (debounceClickable, shimmer, shadow helpers)
│   │       └── commonMain/composeResources/
│   │           ├── font/           (Inter-Regular.ttf, Inter-Bold.ttf ...)
│   │           └── drawable/       (ic_*.xml, placeholder, error, logo)
│   │
│   ├── localization/                      # ★ multi-language
│   │   └── src/
│   │       ├── commonMain/
│   │       │   ├── kotlin/.../localization/
│   │       │   │   ├── AppLanguage.kt            # enum: EN, ES, HI, AR ...
│   │       │   │   ├── LocaleManager.kt          # get/set language, RTL detection
│   │       │   │   ├── LocalAppLocale.kt         # expect/actual runtime override
│   │       │   │   └── Formatters.kt             # date, number, currency per locale
│   │       │   └── composeResources/
│   │       │       ├── values/strings.xml        # default (English)
│   │       │       ├── values-es/strings.xml
│   │       │       ├── values-hi/strings.xml
│   │       │       └── values-ar/strings.xml     # RTL
│   │       └── androidMain/ iosMain/ desktopMain/ wasmJsMain/   # actual LocalAppLocale
│   │
│   ├── navigation/                        # navigator abstraction, route contracts
│   │   └── Navigator.kt, NavigationEvent.kt
│   │
│   ├── ui/                                # reusable presentation helpers (not design tokens)
│   │   └── src/commonMain/kotlin/.../ui/
│   │       ├── mvi/          MviViewModel.kt, UiState.kt, UiEvent.kt, UiEffect.kt
│   │       ├── paging/       PagingList.kt
│   │       ├── util/         ObserveAsEvents.kt, UiText.kt, StringResourceExt.kt
│   │       └── permission/   PermissionHandler.kt        # expect/actual
│   │
│   ├── platform/                          # expect/actual device services
│   │   └── src/commonMain/kotlin/.../platform/
│   │       ├── PlatformInfo.kt           # OS, version, app version, device id
│   │       ├── ShareService.kt
│   │       ├── ClipboardService.kt
│   │       ├── HapticService.kt
│   │       ├── BiometricAuth.kt
│   │       ├── FilePicker.kt / ImagePicker.kt
│   │       ├── UrlLauncher.kt
│   │       └── AppReview.kt
│   │
│   ├── analytics/                         # interface + Firebase/other implementations
│   │   └── Analytics.kt, AnalyticsEvent.kt, CrashReporter.kt
│   │
│   ├── config/                            # build config & feature flags
│   │   └── AppConfig.kt, Environment.kt (DEV | STAGING | PROD), FeatureFlags.kt, RemoteConfig.kt
│   │
│   └── testing/                           # fakes, test dispatchers, test rules
│       └── FakeRepository.kt, TestDispatcherProvider.kt, MainDispatcherRule.kt
│
├── feature/                               # one folder per feature, each is a clean slice
│   ├── splash/
│   ├── onboarding/
│   ├── auth/
│   │   ├── build.gradle.kts               # id("app.kmp.feature")
│   │   └── src/
│   │       ├── commonMain/kotlin/com/example/feature/auth/
│   │       │   ├── domain/
│   │       │   │   ├── model/         User.kt, Credentials.kt, Session.kt
│   │       │   │   ├── repository/    AuthRepository.kt            # interface
│   │       │   │   └── usecase/       LoginUseCase.kt, LogoutUseCase.kt, RegisterUseCase.kt, ObserveSessionUseCase.kt
│   │       │   ├── data/
│   │       │   │   ├── remote/        AuthApi.kt, dto/LoginRequestDto.kt, dto/LoginResponseDto.kt
│   │       │   │   ├── local/         SessionLocalDataSource.kt, UserEntity.kt, UserDao.kt
│   │       │   │   ├── mapper/        AuthMappers.kt               # DTO/Entity ⇄ Model
│   │       │   │   └── repository/    AuthRepositoryImpl.kt
│   │       │   ├── presentation/
│   │       │   │   ├── login/         LoginScreen.kt, LoginViewModel.kt, LoginContract.kt
│   │       │   │   ├── register/      RegisterScreen.kt, RegisterViewModel.kt, RegisterContract.kt
│   │       │   │   └── components/    feature-specific composables
│   │       │   ├── navigation/        AuthNavGraph.kt, AuthRoutes.kt
│   │       │   └── di/                AuthModule.kt                # Koin module
│   │       ├── commonTest/            # use case, mapper, ViewModel tests
│   │       └── commonMain/composeResources/   # feature-only strings/images (optional)
│   ├── home/
│   ├── profile/
│   ├── settings/                          # theme mode + language picker + about
│   └── <new-feature>/                     # copy the auth layout
│
├── quality/
│   ├── detekt.yml
│   ├── .editorconfig                      # ktlint / spotless rules
│   └── konsist/                           # architecture tests (layer rules)
│
├── .github/workflows/
│   ├── ci.yml                             # build + test + detekt on PR
│   ├── release-android.yml
│   └── release-ios.yml
│
├── fastlane/                              # store deployment (optional)
├── docs/                                  # ADRs, architecture notes
└── README.md
```

### Module dependency map

```
app/*  ──►  shared  ──►  feature/*  ──►  core/(designsystem, ui, navigation, localization, analytics, platform, config)
                              │
                              ├──► core/network, core/database, core/datastore, core/security   (data layer only)
                              └──► core/common, core/model                                       (everywhere)
```

---

## 4. Version catalog (`gradle/libs.versions.toml`)

Only the first three are verified here. For every `# set latest` entry, copy the current stable version from its release page.

```toml
[versions]
kotlin                = "2.5.0"
compose-multiplatform = "1.12.2"
agp                   = "9.1.2"          # minimum for Compose 1.12; use latest 9.x

ksp                   = "# set latest (must match Kotlin 2.5.x)"
coroutines            = "# set latest"
serialization         = "# set latest"
datetime              = "# set latest"
ktor                  = "# set latest (3.x)"
koin                  = "# set latest (BOM)"
room                  = "# set latest"
sqlite                = "# set latest (bundled driver)"
datastore             = "# set latest"
coil                  = "# set latest (3.x)"
navigation            = "# set latest (JetBrains navigation-compose)"
lifecycle             = "# set latest (JetBrains lifecycle-viewmodel-compose)"
kermit                = "# set latest"
buildkonfig           = "# set latest"
detekt                = "# set latest"
kover                 = "# set latest"
turbine               = "# set latest"
mokkery               = "# set latest"
konsist               = "# set latest"

[libraries]
# Kotlin
kotlinx-coroutines-core    = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-core",    version.ref = "coroutines" }
kotlinx-coroutines-test    = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-test",    version.ref = "coroutines" }
kotlinx-serialization-json = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "serialization" }
kotlinx-datetime           = { module = "org.jetbrains.kotlinx:kotlinx-datetime",           version.ref = "datetime" }

# Networking
ktor-client-core           = { module = "io.ktor:ktor-client-core",                  version.ref = "ktor" }
ktor-client-content        = { module = "io.ktor:ktor-client-content-negotiation",   version.ref = "ktor" }
ktor-serialization-json    = { module = "io.ktor:ktor-serialization-kotlinx-json",   version.ref = "ktor" }
ktor-client-auth           = { module = "io.ktor:ktor-client-auth",                  version.ref = "ktor" }
ktor-client-logging        = { module = "io.ktor:ktor-client-logging",               version.ref = "ktor" }
ktor-client-okhttp         = { module = "io.ktor:ktor-client-okhttp",                version.ref = "ktor" }
ktor-client-darwin         = { module = "io.ktor:ktor-client-darwin",                version.ref = "ktor" }
ktor-client-js             = { module = "io.ktor:ktor-client-js",                    version.ref = "ktor" }

# DI
koin-bom                   = { module = "io.insert-koin:koin-bom",                   version.ref = "koin" }
koin-core                  = { module = "io.insert-koin:koin-core" }
koin-compose               = { module = "io.insert-koin:koin-compose" }
koin-compose-viewmodel     = { module = "io.insert-koin:koin-compose-viewmodel" }
koin-android               = { module = "io.insert-koin:koin-android" }
koin-test                  = { module = "io.insert-koin:koin-test" }

# Storage
room-runtime               = { module = "androidx.room:room-runtime",                version.ref = "room" }
room-compiler              = { module = "androidx.room:room-compiler",               version.ref = "room" }
sqlite-bundled             = { module = "androidx.sqlite:sqlite-bundled",            version.ref = "sqlite" }
datastore-preferences      = { module = "androidx.datastore:datastore-preferences",  version.ref = "datastore" }

# UI
coil-compose               = { module = "io.coil-kt.coil3:coil-compose",             version.ref = "coil" }
coil-network-ktor          = { module = "io.coil-kt.coil3:coil-network-ktor3",       version.ref = "coil" }
navigation-compose         = { module = "org.jetbrains.androidx.navigation:navigation-compose",         version.ref = "navigation" }
lifecycle-viewmodel        = { module = "org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose", version.ref = "lifecycle" }

# Logging
kermit                     = { module = "co.touchlab:kermit",                        version.ref = "kermit" }

# Testing
turbine                    = { module = "app.cash.turbine:turbine",                  version.ref = "turbine" }
konsist                    = { module = "com.lemonappdev:konsist",                   version.ref = "konsist" }

[plugins]
kotlin-multiplatform       = { id = "org.jetbrains.kotlin.multiplatform",            version.ref = "kotlin" }
kotlin-serialization       = { id = "org.jetbrains.kotlin.plugin.serialization",     version.ref = "kotlin" }
kotlin-compose             = { id = "org.jetbrains.kotlin.plugin.compose",           version.ref = "kotlin" }
compose-multiplatform      = { id = "org.jetbrains.compose",                         version.ref = "compose-multiplatform" }
android-application        = { id = "com.android.application",                       version.ref = "agp" }
android-kmp-library        = { id = "com.android.kotlin.multiplatform.library",      version.ref = "agp" }
ksp                        = { id = "com.google.devtools.ksp",                       version.ref = "ksp" }
room                       = { id = "androidx.room",                                 version.ref = "room" }
buildkonfig                = { id = "com.codingfeline.buildkonfig",                  version.ref = "buildkonfig" }
detekt                     = { id = "io.gitlab.arturbosch.detekt",                   version.ref = "detekt" }
kover                      = { id = "org.jetbrains.kotlinx.kover",                   version.ref = "kover" }
```

> Material3 note: in Compose Multiplatform 1.12.x the `org.jetbrains.compose.material3` artifact is tied to a Material3 1.5 pre-release line. Check the Compose Multiplatform "What's new" dependency table when you pick the version.

---

## 5. Recommended packages (what each one is for)

| Area | Package | Why |
|---|---|---|
| UI | Compose Multiplatform + Material3 | One UI for all targets |
| Navigation | JetBrains `navigation-compose` with `@Serializable` routes | Type-safe, deep links, shared back stack |
| State | `lifecycle-viewmodel-compose` | Shared ViewModel on every platform |
| DI | Koin (`koin-compose-viewmodel`) | Simple, KMP-native, `koinViewModel()` |
| Networking | Ktor client 3 + content negotiation + auth + logging | Per-platform engines |
| JSON | kotlinx.serialization | Compile-time, multiplatform |
| Database | Room KMP + bundled SQLite driver | Offline-first, same DAO API everywhere |
| Key-value | DataStore Preferences | Theme, language, onboarding flag |
| Secure storage | Keystore / Keychain actuals (or a KMP secure-storage lib) | Tokens never in plain prefs |
| Images | Coil 3 (`coil-compose` + `coil-network-ktor3`) | Async load, cache, placeholders |
| Date/time | kotlinx-datetime | Time zones and formatting |
| Logging | Kermit | One logger for all platforms |
| Resources | Compose Resources (`Res.string`, `Res.drawable`, `Res.font`) | Strings per locale, images, fonts |
| Build config | BuildKonfig | DEV / STAGING / PROD constants |
| Quality | Detekt, ktlint/Spotless, Kover | Style, static analysis, coverage |
| Testing | kotlin.test, Turbine, Mokkery (or fakes), Konsist, Compose UI test v2 | Unit, Flow, architecture, UI tests |
| Crash/analytics | Firebase via a KMP wrapper or native SDKs behind `Analytics`/`CrashReporter` interfaces | Swap vendor without touching features |
| Push | FCM / APNs behind a `PushService` interface | Platform actuals |
| Dev tooling | Compose Hot Reload | Fast UI iteration on desktop |

---

## 6. Key code skeletons

### 6.1 Theme (`core/designsystem/theme/AppTheme.kt`)

```kotlin
@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val dark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = rememberColorScheme(dark, dynamicColor)   // expect/actual for dynamic color

    CompositionLocalProvider(
        LocalSpacing provides Spacing(),
        LocalExtraColors provides if (dark) DarkExtraColors else LightExtraColors,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appTypography(),     // uses Res.font.* families
            shapes = AppShapes,
            content = content,
        )
    }
}

object AppTheme {
    val spacing: Spacing @Composable get() = LocalSpacing.current
    val extraColors: ExtraColors @Composable get() = LocalExtraColors.current
}
```

### 6.2 Predefined text element (`components/text/AppText.kt`)

```kotlin
enum class AppTextStyle { DisplayLarge, Headline, Title, Body, BodySmall, Label, Caption }

@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    style: AppTextStyle = AppTextStyle.Body,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    val textStyle = when (style) {
        AppTextStyle.DisplayLarge -> MaterialTheme.typography.displayLarge
        AppTextStyle.Headline     -> MaterialTheme.typography.headlineMedium
        AppTextStyle.Title        -> MaterialTheme.typography.titleMedium
        AppTextStyle.Body         -> MaterialTheme.typography.bodyLarge
        AppTextStyle.BodySmall    -> MaterialTheme.typography.bodyMedium
        AppTextStyle.Label        -> MaterialTheme.typography.labelLarge
        AppTextStyle.Caption      -> MaterialTheme.typography.bodySmall
    }
    Text(text, modifier, color, style = textStyle, textAlign = textAlign, maxLines = maxLines, overflow = overflow)
}

// Resource-based overload so screens never hold hard-coded strings
@Composable
fun AppText(
    res: StringResource,
    modifier: Modifier = Modifier,
    style: AppTextStyle = AppTextStyle.Body,
    vararg args: Any,
) = AppText(stringResource(res, *args), modifier, style)
```

### 6.3 Predefined image element (`components/image/AppImage.kt`)

```kotlin
@Composable
fun AppImage(
    model: Any?,                                   // URL String, DrawableResource, ByteArray ...
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    shape: Shape = RectangleShape,
    placeholder: DrawableResource = Res.drawable.img_placeholder,
    error: DrawableResource = Res.drawable.img_error,
) {
    when (model) {
        is DrawableResource -> Image(
            painter = painterResource(model),
            contentDescription = contentDescription,
            modifier = modifier.clip(shape),
            contentScale = contentScale,
        )
        else -> AsyncImage(
            model = model,
            contentDescription = contentDescription,
            modifier = modifier.clip(shape),
            contentScale = contentScale,
            placeholder = painterResource(placeholder),
            error = painterResource(error),
        )
    }
}
```

`AppAvatar`, `AppIcon` and `ImagePlaceholder` wrap `AppImage` with fixed sizes, circle shape and fallback initials.

### 6.4 Multi-language

`core/localization/commonMain/composeResources/values/strings.xml`
```xml
<resources>
    <string name="app_name">My App</string>
    <string name="login_title">Welcome back</string>
    <string name="items_count">%1$d items</string>
    <plurals name="notifications">
        <item quantity="one">%1$d notification</item>
        <item quantity="other">%1$d notifications</item>
    </plurals>
</resources>
```
Add `values-es/`, `values-hi/`, `values-ar/` with the same keys. New language = new folder + one enum entry.

Runtime language switch (in-app picker, no restart):

```kotlin
enum class AppLanguage(val tag: String, val isRtl: Boolean = false) {
    SYSTEM(""), EN("en"), ES("es"), HI("hi"), AR("ar", isRtl = true)
}

// expect/actual: sets the default locale (Android/Desktop: Locale.setDefault,
// iOS: NSUserDefaults "AppleLanguages", Web: document lang)
expect object LocalAppLocale {
    @Composable infix fun provides(tag: String?): ProvidedValue<*>
}

@Composable
fun App(language: AppLanguage, themeMode: ThemeMode) {
    CompositionLocalProvider(
        LocalAppLocale provides language.tag,
        LocalLayoutDirection provides if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr,
    ) {
        key(language) {                // recreate content when language changes
            AppTheme(themeMode) { AppNavGraph() }
        }
    }
}
```

The selected language and theme mode are saved in `AppPreferences` (DataStore) and exposed by `AppViewModel`.

### 6.5 Result and error model (`core/common/result`)

```kotlin
sealed interface AppResult<out T, out E : AppError> {
    data class Success<T>(val data: T) : AppResult<T, Nothing>
    data class Failure<E : AppError>(val error: E) : AppResult<Nothing, E>
}

sealed interface DataError : AppError {
    enum class Network : DataError { NO_INTERNET, TIMEOUT, UNAUTHORIZED, FORBIDDEN, NOT_FOUND, SERVER, SERIALIZATION, UNKNOWN }
    enum class Local : DataError { DISK_FULL, NOT_FOUND, UNKNOWN }
}
```

`UiText` maps every error to a localized `StringResource`, so error messages are translated too.

### 6.6 Domain → Data → Presentation example

```kotlin
// domain
interface AuthRepository {
    suspend fun login(email: String, password: String): AppResult<User, DataError>
    fun observeSession(): Flow<Session?>
}
class LoginUseCase(private val repo: AuthRepository, private val validator: Validators) {
    suspend operator fun invoke(email: String, password: String) =
        if (!validator.isEmail(email)) AppResult.Failure(ValidationError.InvalidEmail)
        else repo.login(email, password)
}

// data
class AuthRepositoryImpl(
    private val api: AuthApi,
    private val local: SessionLocalDataSource,
    private val dispatchers: DispatcherProvider,
) : AuthRepository { /* call api, map DTO → model, persist session */ }

// presentation
data class LoginState(val email: String = "", val password: String = "", val isLoading: Boolean = false, val error: UiText? = null)
sealed interface LoginEvent { data class EmailChanged(val v: String) : LoginEvent; data object Submit : LoginEvent }
sealed interface LoginEffect { data object NavigateHome : LoginEffect; data class ShowSnackbar(val msg: UiText) : LoginEffect }

class LoginViewModel(private val login: LoginUseCase) : MviViewModel<LoginState, LoginEvent, LoginEffect>(LoginState()) {
    override fun onEvent(event: LoginEvent) { /* reduce state, launch use case, emit effects */ }
}
```

### 6.7 Koin wiring

```kotlin
// feature/auth/di/AuthModule.kt
val authModule = module {
    singleOf(::AuthApi)
    singleOf(::AuthRepositoryImpl) bind AuthRepository::class
    factoryOf(::LoginUseCase)
    viewModelOf(::LoginViewModel)
}

// shared/di/KoinInitializer.kt
fun initKoin(platformModule: Module, config: KoinAppDeclaration? = null) = startKoin {
    config?.invoke(this)
    modules(platformModule, coreModules, authModule, homeModule, profileModule, settingsModule)
}
```

### 6.8 Navigation (type-safe)

```kotlin
@Serializable data object SplashRoute
@Serializable data object LoginRoute
@Serializable data object HomeRoute
@Serializable data class ProfileRoute(val userId: String)
```

---

## 7. What the base project already covers for the future

| Need | Where it lives | Status in base |
|---|---|---|
| Light / dark / system theme + dynamic color | `core/designsystem/theme`, `core/datastore` | Ready |
| Multi-language + RTL + runtime switch | `core/localization` | Ready |
| Predefined Text / Image / Button / Input components | `core/designsystem/components` | Ready |
| Responsive phone / tablet / desktop layouts | `core/designsystem/adaptive` | Ready |
| Environments (dev / staging / prod) | `core/config` + BuildKonfig | Ready |
| Feature flags + remote config | `core/config` | Interface ready, plug a provider |
| Auth tokens + refresh + secure storage | `core/network` AuthPlugin, `core/security` | Skeleton |
| Offline-first cache + sync | `core/database` + repository pattern | Skeleton |
| Connectivity awareness | `core/network/connectivity` | Skeleton |
| Analytics + crash reporting | `core/analytics` | Interfaces, plug a vendor |
| Push notifications | `core/platform` (`PushService`) | Add when needed |
| Deep links / universal links | `shared/navigation/DeepLinks.kt` | Skeleton |
| Permissions (camera, location, notifications) | `core/ui/permission` | expect/actual |
| Biometric login | `core/platform/BiometricAuth` | expect/actual |
| Force update / maintenance mode | `shared/state/AppViewModel` | Add flag check |
| Pagination | `core/ui/paging` | Skeleton |
| In-app purchases / subscriptions | New `feature/billing` | Add later |
| Accessibility (content descriptions, font scale, contrast) | Built into design-system components | Ready |
| Architecture enforcement | `quality/konsist` tests | Ready |
| CI/CD | `.github/workflows`, `fastlane/` | Skeleton |

---

## 8. Setup order (do it in this sequence)

1. Create the project with the KMP wizard (Android, iOS, Desktop, Web), or generate it from the structure above.
2. Add `gradle/libs.versions.toml` and set every `# set latest` version from the library release pages.
3. Write the convention plugins in `build-logic` first, so no module repeats Gradle config.
4. Build `core:common`, `core:designsystem`, `core:localization`, `core:ui` and `core:config`.
5. Add `core:network`, `core:database`, `core:datastore`, `core:security`.
6. Wire `shared` (App.kt, Koin, NavGraph) and the four `app/*` entry points.
7. Build `feature:auth` as the reference slice, then copy its layout for every other feature.
8. Add Detekt, ktlint, Kover, Konsist tests and the CI workflow.

---

## 9. Conventions

- **Naming:** `XxxScreen` (stateful entry) → `XxxContent` (stateless, previewable) → `XxxViewModel` → `XxxState / XxxEvent / XxxEffect`.
- **No hard-coded strings, colors, dp or fonts** in feature code. Use `Res.string.*`, `MaterialTheme.colorScheme`, `AppTheme.spacing`, `AppText`, `AppImage`.
- **Features never import other features.** Cross-feature navigation goes through `core:navigation` routes.
- **Domain is pure Kotlin.** Konsist test fails the build if `domain` imports `io.ktor`, `androidx.room`, `androidx.compose` or `org.koin`.
- **One mapper file per data source,** DTO and Entity classes never leak above the data layer.
- **Every new feature checklist:** domain model → repository interface → use cases → DTO/Entity + mappers → repository impl → Koin module → contract (State/Event/Effect) → ViewModel → Screen → route → strings in every language → tests.
- **Every new language checklist:** add `values-xx/strings.xml`, add the `AppLanguage` entry, test layout at 200% font scale, and test RTL if applicable.
