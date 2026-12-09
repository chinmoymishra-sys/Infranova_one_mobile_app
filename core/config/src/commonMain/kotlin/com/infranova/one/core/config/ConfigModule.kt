package com.infranova.one.core.config

import org.koin.dsl.module

val configModule =
    module {
        single { AppConfig.fromBuild() }
        single<RemoteConfig> { LocalRemoteConfig() }
        single { FeatureFlags(get()) }
    }
