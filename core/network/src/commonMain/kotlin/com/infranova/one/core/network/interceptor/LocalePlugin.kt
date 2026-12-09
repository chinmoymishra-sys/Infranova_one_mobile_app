package com.infranova.one.core.network.interceptor

import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.http.HttpHeaders

internal fun HttpClientConfig<*>.installLocale(languageTag: () -> String?) {
    install(
        createClientPlugin("AppLocale") {
            onRequest { request, _ ->
                languageTag()?.takeIf { it.isNotBlank() }?.let { request.headers[HttpHeaders.AcceptLanguage] = it }
            }
        },
    )
}
