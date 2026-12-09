package com.infranova.one.feature.onboarding.domain.usecase

import com.infranova.one.feature.onboarding.domain.repository.OnboardingRepository

class CompleteOnboardingUseCase(
    private val repository: OnboardingRepository,
) {
    suspend operator fun invoke() = repository.complete()
}
