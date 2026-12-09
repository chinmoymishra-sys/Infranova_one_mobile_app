plugins {
    id("app.kmp.compose")
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.infranova.one.core.designsystem.resources"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.foundation)
            api(libs.compose.ui)
            api(libs.compose.material3)
            api(libs.compose.resources)
            api(project(":core:localization"))
            implementation(project(":core:common"))
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor)
        }
        androidMain.dependencies {
            implementation(libs.androidx.core)
        }
    }
}
