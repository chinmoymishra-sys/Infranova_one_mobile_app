import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.BOOLEAN
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING

plugins {
    id("app.kmp.library")
    alias(libs.plugins.buildkonfig)
}

val environment = providers.gradleProperty("app.environment").getOrElse("dev").lowercase()
require(environment in setOf("dev", "staging", "prod")) { "app.environment must be dev, staging or prod" }

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
        }
    }
}

buildkonfig {
    packageName = "com.infranova.one.core.config"

    defaultConfigs {
        buildConfigField(STRING, "ENVIRONMENT", environment.uppercase())
        // TODO: replace the .example.invalid hosts with the real API hosts.
        buildConfigField(
            STRING,
            "BASE_URL",
            when (environment) {
                "prod" -> "https://api.example.invalid/"
                "staging" -> "https://staging-api.example.invalid/"
                else -> "https://dev-api.example.invalid/"
            },
        )
        // The in-memory fake backend is only ever enabled for dev builds.
        buildConfigField(BOOLEAN, "USE_FAKE_BACKEND", (environment == "dev").toString())
        buildConfigField(STRING, "VERSION_NAME", providers.gradleProperty("app.versionName").get())
    }
}
