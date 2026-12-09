package com.infranova.one.core.network.interceptor

import com.infranova.one.core.network.ApiEndpoints
import com.infranova.one.core.network.dto.TokenDto
import io.ktor.client.HttpClientConfig
import io.ktor.client.call.body
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.Url
import io.ktor.http.contentType
import io.ktor.http.isSuccess

/** Implemented on top of secure storage. */
interface AuthTokenStore {
    suspend fun tokens(): TokenDto?

    suspend fun save(tokens: TokenDto)

    suspend fun clear()
}

internal fun HttpClientConfig<*>.installAuth(
    baseUrl: String,
    store: AuthTokenStore,
) {
    val apiHost = Url(baseUrl).host
    install(Auth) {
        bearer {
            // Tokens are re-read each time so logout takes effect immediately.
            cacheTokens = false
            // Never attach the token to third-party hosts.
            sendWithoutRequest { request -> request.url.host == apiHost }
            loadTokens { store.tokens()?.let { BearerTokens(it.accessToken, it.refreshToken) } }
            refreshTokens {
                val refresh = oldTokens?.refreshToken ?: return@refreshTokens null
                val response =
                    client.post(ApiEndpoints.REFRESH) {
                        markAsRefreshTokenRequest()
                        contentType(ContentType.Application.Json)
                        setBody(mapOf("refreshToken" to refresh))
                    }
                if (!response.status.isSuccess()) {
                    store.clear()
                    return@refreshTokens null
                }
                val tokens = response.body<TokenDto>()
                store.save(tokens)
                BearerTokens(tokens.accessToken, tokens.refreshToken)
            }
        }
    }
}
