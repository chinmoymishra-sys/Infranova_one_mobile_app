import androidx.room.gradle.RoomExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Room for every target that supports it. Adds a `nonWebMain` source set shared by
 * Android, iOS and Desktop; the web target provides its own storage.
 */
class KmpRoomConventionPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit =
        with(target) {
            pluginManager.apply("com.google.devtools.ksp")
            pluginManager.apply("androidx.room")

            extensions.configure<RoomExtension> {
                schemaDirectory("$projectDir/schemas")
            }

            extensions.configure<KotlinMultiplatformExtension> {
                val nonWebMain = sourceSets.maybeCreate("nonWebMain")
                nonWebMain.dependsOn(sourceSets.getByName("commonMain"))
                listOf("androidMain", "iosMain", "desktopMain").forEach {
                    sourceSets.getByName(it).dependsOn(nonWebMain)
                }
                nonWebMain.dependencies {
                    implementation(libs.lib("room-runtime"))
                    implementation(libs.lib("sqlite-bundled"))
                }
            }

            dependencies {
                listOf("kspAndroid", "kspIosArm64", "kspIosSimulatorArm64", "kspDesktop").forEach {
                    add(it, libs.lib("room-compiler"))
                }
            }
        }
}
