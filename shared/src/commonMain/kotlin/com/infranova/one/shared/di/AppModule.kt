package com.infranova.one.shared.di

import com.infranova.one.core.analytics.analyticsModule
import com.infranova.one.core.common.dispatcher.DefaultDispatcherProvider
import com.infranova.one.core.common.dispatcher.DispatcherProvider
import com.infranova.one.core.common.validation.Validators
import com.infranova.one.core.config.AppConfig
import com.infranova.one.core.config.configModule
import com.infranova.one.core.database.databaseModule
import com.infranova.one.core.datastore.dataStoreModule
import com.infranova.one.core.navigation.navigationModule
import com.infranova.one.core.network.LanguageTagProvider
import com.infranova.one.core.network.networkModule
import com.infranova.one.core.platform.deviceModule
import com.infranova.one.core.security.securityModule
import com.infranova.one.feature.auth.di.authModule
import com.infranova.one.feature.home.di.homeModule
import com.infranova.one.feature.onboarding.di.onboardingModule
import com.infranova.one.feature.profile.di.profileModule
import com.infranova.one.feature.settings.di.settingsModule
import com.infranova.one.feature.splash.di.splashModule
import com.infranova.one.shared.state.AppViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import kotlin.concurrent.Volatile

/** Latest selected language, sent as Accept-Language. */
class CurrentLanguage : LanguageTagProvider {
    @Volatile
    var tag: String = ""

    override fun current(): String = tag
}

private val appCoreModule =
    module {
        single<DispatcherProvider> { DefaultDispatcherProvider() }
        single { Validators() }
        single { CurrentLanguage() } bind LanguageTagProvider::class
        viewModelOf(::AppViewModel)
    }

fun appModules(config: AppConfig = AppConfig.fromBuild()): List<Module> =
    listOf(
        appCoreModule,
        configModule,
        analyticsModule,
        navigationModule,
        networkModule(config.baseUrl, config.isDebug),
        databaseModule,
        dataStoreModule,
        securityModule,
        deviceModule,
        splashModule,
        onboardingModule,
        authModule,
        homeModule,
        profileModule,
        settingsModule,
    )
