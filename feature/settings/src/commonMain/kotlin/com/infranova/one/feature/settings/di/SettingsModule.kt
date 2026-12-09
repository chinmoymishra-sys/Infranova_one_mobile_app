package com.infranova.one.feature.settings.di

import com.infranova.one.feature.settings.data.repository.SettingsRepositoryImpl
import com.infranova.one.feature.settings.domain.repository.SettingsRepository
import com.infranova.one.feature.settings.presentation.SettingsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val settingsModule =
    module {
        singleOf(::SettingsRepositoryImpl) bind SettingsRepository::class
        viewModelOf(::SettingsViewModel)
    }
