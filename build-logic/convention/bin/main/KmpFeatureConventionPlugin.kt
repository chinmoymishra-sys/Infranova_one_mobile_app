import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/** A feature slice: domain + data + presentation. Features never depend on other features. */
class KmpFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit =
        with(target) {
            pluginManager.apply("app.kmp.compose")
            pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

            extensions.configure<KotlinMultiplatformExtension> {
                sourceSets.getByName("commonMain").dependencies {
                    listOf(
                        "common",
                        "model",
                        "designsystem",
                        "localization",
                        "ui",
                        "navigation",
                        "analytics",
                        "config",
                        "platform",
                        // data layer only
                        "network",
                        "database",
                        "datastore",
                        "security",
                    ).forEach { implementation(project(":core:$it")) }

                    implementation(libs.lib("lifecycle-viewmodel"))
                    implementation(libs.lib("lifecycle-runtime-compose"))
                    implementation(libs.lib("navigation-compose"))
                    implementation(libs.lib("koin-core"))
                    implementation(libs.lib("koin-compose"))
                    implementation(libs.lib("koin-compose-viewmodel"))
                    implementation(libs.lib("kotlinx-serialization-json"))
                }
                sourceSets.getByName("commonTest").dependencies {
                    implementation(project(":core:testing"))
                    implementation(libs.lib("turbine"))
                }
            }
        }
}
