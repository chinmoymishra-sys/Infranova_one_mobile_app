package com.infranova.one.core.config

data class AppConfig(
    val environment: Environment,
    val baseUrl: String,
    val useFakeBackend: Boolean,
    val versionName: String,
) {
    val isDebug: Boolean get() = environment != Environment.PROD

    companion object {
        fun fromBuild() =
            AppConfig(
                environment = Environment.valueOf(BuildKonfig.ENVIRONMENT),
                baseUrl = BuildKonfig.BASE_URL,
                useFakeBackend = BuildKonfig.USE_FAKE_BACKEND,
                versionName = BuildKonfig.VERSION_NAME,
            )
    }
}
