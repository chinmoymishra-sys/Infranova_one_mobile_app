package com.infranova.one.feature.profile.di

import com.infranova.one.feature.profile.domain.usecase.ObserveProfileUseCase
import com.infranova.one.feature.profile.presentation.ProfileViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val profileModule =
    module {
        factoryOf(::ObserveProfileUseCase)
        viewModel { params -> ProfileViewModel(params.get(), get()) }
    }
