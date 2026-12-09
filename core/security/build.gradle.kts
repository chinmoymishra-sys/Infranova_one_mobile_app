plugins {
    id("app.kmp.library")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.koin.core)
        }
    }
}
