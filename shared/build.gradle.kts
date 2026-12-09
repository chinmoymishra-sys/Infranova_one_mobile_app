plugins {
    id("app.kmp.compose")
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    targets.withType<org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget>().configureEach {
        binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            listOf("splash", "onboarding", "auth", "home", "profile", "settings")
                .forEach { implementation(project(":feature:$it")) }
            listOf(
                "common",
                "model",
                "network",
                "database",
                "datastore",
                "security",
                "designsystem",
                "localization",
                "navigation",
                "ui",
                "platform",
                "analytics",
                "config",
            ).forEach { implementation(project(":core:$it")) }

            api(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.lifecycle.viewmodel)
            implementation(libs.lifecycle.runtime.compose)
            implementation(libs.navigation.compose)
        }
        getByName("desktopTest").dependencies {
            implementation(libs.kotlinx.coroutines.swing)
            implementation(libs.ktor.client.core)
        }
    }
}
