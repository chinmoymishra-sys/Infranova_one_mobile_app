plugins {
    id("app.kmp.compose")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":core:common"))
            api(project(":core:localization"))
            api(libs.lifecycle.viewmodel)
            api(libs.lifecycle.runtime.compose)
            implementation(project(":core:designsystem"))
        }
    }
}
