package com.infranova.one.feature.splash.di

import com.infranova.one.feature.splash.data.repository.LaunchRepositoryImpl
import com.infranova.one.feature.splash.domain.repository.LaunchRepository
import com.infranova.one.feature.splash.domain.usecase.ResolveStartDestinationUseCase
import com.infranova.one.feature.splash.presentation.SplashViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val splashModule =
    module {
        singleOf(::LaunchRepositoryImpl) bind LaunchRepository::class
        factoryOf(::ResolveStartDestinationUseCase)
        viewModelOf(::SplashViewModel)
    }
