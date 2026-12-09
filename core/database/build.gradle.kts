plugins {
    id("app.kmp.library")
    id("app.kmp.room")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":core:model"))
            api(libs.koin.core)
        }
    }
}
