plugins {
    alias(libs.plugins.kotlin.jvm)
    id("app.detekt")
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    testImplementation(libs.kotlin.test)
    testImplementation(libs.konsist)
}

tasks.test {
    // The rules read sources from other modules, which Gradle cannot see as inputs.
    outputs.upToDateWhen { false }
    outputs.cacheIf { false }
}
