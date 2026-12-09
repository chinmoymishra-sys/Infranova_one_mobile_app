import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/** Base for every shared module: Android, iOS, Desktop (JVM) and Web (Wasm). */
class KmpLibraryConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalWasmDsl::class)
    override fun apply(target: Project): Unit =
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.multiplatform")
            pluginManager.apply("com.android.kotlin.multiplatform.library")
            pluginManager.apply("app.detekt")
            pluginManager.apply("app.kover")

            extensions.configure<KotlinMultiplatformExtension> {
                jvmToolchain(21)

                targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
                    namespace = moduleNamespace
                    compileSdk = libs.intVersion("android-compileSdk")
                    minSdk = libs.intVersion("android-minSdk")
                    withHostTest {}
                }
                iosArm64()
                iosSimulatorArm64()
                jvm("desktop")
                wasmJs { browser() }

                applyDefaultHierarchyTemplate()

                compilerOptions {
                    freeCompilerArgs.add("-Xexpect-actual-classes")
                }

                sourceSets.getByName("commonMain").dependencies {
                    implementation(libs.lib("kotlinx-coroutines-core"))
                }
                sourceSets.getByName("commonTest").dependencies {
                    implementation(libs.lib("kotlin-test"))
                    implementation(libs.lib("kotlinx-coroutines-test"))
                }
            }
        }
}
