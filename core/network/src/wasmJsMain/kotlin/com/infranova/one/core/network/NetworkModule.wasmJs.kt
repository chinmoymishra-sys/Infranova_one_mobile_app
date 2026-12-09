@file:OptIn(ExperimentalWasmJsInterop::class)

package com.infranova.one.core.network

import com.infranova.one.core.network.connectivity.ConnectivityObserver
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.js.Js
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import org.koin.core.module.Module
import org.koin.dsl.module

private fun isOnline(): Boolean = js("navigator.onLine")

private class WebConnectivityObserver : ConnectivityObserver {
    override val isConnected: Flow<Boolean> =
        flow {
            while (true) {
                emit(isOnline())
                delay(3_000)
            }
        }.distinctUntilChanged()
}

internal actual val networkPlatformModule: Module =
    module {
        single<HttpClientEngine> { Js.create() }
        single<ConnectivityObserver> { WebConnectivityObserver() }
    }
