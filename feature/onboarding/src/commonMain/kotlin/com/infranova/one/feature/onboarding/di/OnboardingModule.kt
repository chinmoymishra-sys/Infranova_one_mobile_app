package com.infranova.one.feature.onboarding.di

import com.infranova.one.feature.onboarding.data.repository.OnboardingRepositoryImpl
import com.infranova.one.feature.onboarding.domain.repository.OnboardingRepository
import com.infranova.one.feature.onboarding.domain.usecase.CompleteOnboardingUseCase
import com.infranova.one.feature.onboarding.presentation.OnboardingViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val onboardingModule =
    module {
        singleOf(::OnboardingRepositoryImpl) bind OnboardingRepository::class
        factoryOf(::CompleteOnboardingUseCase)
        viewModelOf(::OnboardingViewModel)
    }
