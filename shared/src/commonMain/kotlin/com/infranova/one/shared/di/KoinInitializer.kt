package com.infranova.one.shared.di

import com.infranova.one.core.common.logger.AppLogger
import com.infranova.one.core.config.AppConfig
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration

/** Call once per process, before the first composition. */
fun initKoin(
    platformModule: Module? = null,
    config: KoinAppDeclaration? = null,
) {
    val appConfig = AppConfig.fromBuild()
    AppLogger.init(appConfig.isDebug)
    startKoin {
        config?.invoke(this)
        modules(listOfNotNull(platformModule) + appModules(appConfig))
    }
}
