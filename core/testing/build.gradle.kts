plugins {
    id("app.kmp.library")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":core:common"))
            api(project(":core:model"))
            api(libs.kotlinx.coroutines.test)
            api(libs.kotlin.test)
        }
    }
}
