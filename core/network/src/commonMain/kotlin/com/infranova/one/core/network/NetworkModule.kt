package com.infranova.one.core.network

import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.Module
import org.koin.dsl.module

/** Platform HTTP engine and connectivity observer. */
internal expect val networkPlatformModule: Module

/**
 * The app module must also provide `AuthTokenStore`, and a `LanguageTagProvider`.
 */
fun interface LanguageTagProvider {
    fun current(): String?
}

fun networkModule(
    baseUrl: String,
    debug: Boolean,
): Module =
    module {
        includes(networkPlatformModule)
        single {
            val language = get<LanguageTagProvider>()
            HttpClientFactory(baseUrl, debug, get()) { language.current() }.create(get<HttpClientEngine>())
        }
    }
