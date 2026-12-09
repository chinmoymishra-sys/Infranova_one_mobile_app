package com.infranova.one.core.network.interceptor

import com.infranova.one.core.common.logger.AppLogger
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.HttpHeaders

/** Headers only: bodies can carry passwords and tokens. */
internal fun HttpClientConfig<*>.installLogging() {
    install(Logging) {
        logger =
            object : Logger {
                override fun log(message: String) = AppLogger.d(message)
            }
        level = LogLevel.HEADERS
        sanitizeHeader { it == HttpHeaders.Authorization || it == HttpHeaders.Cookie }
    }
}
