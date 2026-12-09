plugins {
    `kotlin-dsl`
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    compileOnly(libs.gradle.kotlin)
    compileOnly(libs.gradle.android)
    compileOnly(libs.gradle.compose)
    compileOnly(libs.gradle.ksp)
    compileOnly(libs.gradle.room)
    compileOnly(libs.gradle.detekt)
    compileOnly(libs.gradle.kover)
}

gradlePlugin {
    plugins {
        fun add(
            pluginId: String,
            className: String,
        ) = create(pluginId) {
            id = pluginId
            implementationClass = className
        }
        add("app.kmp.library", "KmpLibraryConventionPlugin")
        add("app.kmp.compose", "KmpComposeConventionPlugin")
        add("app.kmp.feature", "KmpFeatureConventionPlugin")
        add("app.kmp.room", "KmpRoomConventionPlugin")
        add("app.detekt", "DetektConventionPlugin")
        add("app.kover", "KoverConventionPlugin")
    }
}
