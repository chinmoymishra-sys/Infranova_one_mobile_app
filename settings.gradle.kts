rootProject.name = "InfranovaOne"

pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

include(":app:androidApp", ":app:desktopApp", ":app:webApp")
include(":shared")
include(
    ":core:common",
    ":core:model",
    ":core:network",
    ":core:database",
    ":core:datastore",
    ":core:security",
    ":core:designsystem",
    ":core:localization",
    ":core:navigation",
    ":core:ui",
    ":core:platform",
    ":core:analytics",
    ":core:config",
    ":core:testing",
)
include(
    ":feature:splash",
    ":feature:onboarding",
    ":feature:auth",
    ":feature:home",
    ":feature:profile",
    ":feature:settings",
)
include(":quality:konsist")
