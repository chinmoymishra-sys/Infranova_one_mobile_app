package com.infranova.one.core.network

import com.infranova.one.core.network.interceptor.AuthTokenStore
import com.infranova.one.core.network.interceptor.installAuth
import com.infranova.one.core.network.interceptor.installLocale
import com.infranova.one.core.network.interceptor.installLogging
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

val NetworkJson =
    Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

class HttpClientFactory(
    private val baseUrl: String,
    private val debug: Boolean,
    private val tokenStore: AuthTokenStore,
    private val languageTag: () -> String?,
) {
    fun create(engine: HttpClientEngine): HttpClient =
        HttpClient(engine) {
            install(ContentNegotiation) { json(NetworkJson) }
            install(HttpTimeout) {
                requestTimeoutMillis = 30_000
                connectTimeoutMillis = 15_000
                socketTimeoutMillis = 30_000
            }
            installAuth(baseUrl, tokenStore)
            installLocale(languageTag)
            if (debug) installLogging()
            defaultRequest {
                url(baseUrl)
                contentType(ContentType.Application.Json)
            }
        }
}
