plugins {
    id("app.kmp.library")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines.core)
            api(libs.koin.core)
        }
        // DataStore is used everywhere except web, which uses localStorage.
        val nonWebMain =
            maybeCreate("nonWebMain").apply {
                dependsOn(commonMain.get())
                dependencies { implementation(libs.datastore.preferences) }
            }
        listOf("androidMain", "iosMain", "desktopMain").forEach { getByName(it).dependsOn(nonWebMain) }
    }
}
