package com.infranova.one.core.network

import com.infranova.one.core.network.connectivity.ConnectivityObserver
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.NetworkInterface

/** The JVM has no network callback, so interfaces are polled. */
private class DesktopConnectivityObserver : ConnectivityObserver {
    override val isConnected: Flow<Boolean> =
        flow {
            while (true) {
                emit(hasActiveInterface())
                delay(5_000)
            }
        }.distinctUntilChanged().flowOn(Dispatchers.IO)

    private fun hasActiveInterface(): Boolean =
        runCatching { NetworkInterface.getNetworkInterfaces().asSequence().any { it.isUp && !it.isLoopback } }
            .getOrDefault(false)
}

internal actual val networkPlatformModule: Module =
    module {
        single<HttpClientEngine> { OkHttp.create() }
        single<ConnectivityObserver> { DesktopConnectivityObserver() }
    }
