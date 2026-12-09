package com.infranova.one.feature.splash.domain.usecase

import com.infranova.one.feature.splash.domain.model.StartDestination
import com.infranova.one.feature.splash.domain.repository.LaunchRepository

class ResolveStartDestinationUseCase(
    private val repository: LaunchRepository,
) {
    suspend operator fun invoke(): StartDestination =
        when {
            repository.isSignedIn() -> StartDestination.HOME
            repository.isOnboardingDone() -> StartDestination.LOGIN
            else -> StartDestination.ONBOARDING
        }
}
