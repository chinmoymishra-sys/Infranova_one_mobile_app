plugins {
    id("app.kmp.compose")
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.infranova.one.core.localization.resources"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.resources)
        }
    }
}
