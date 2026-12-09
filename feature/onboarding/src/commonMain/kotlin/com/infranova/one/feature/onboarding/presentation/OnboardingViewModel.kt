package com.infranova.one.feature.onboarding.presentation

import androidx.lifecycle.viewModelScope
import com.infranova.one.core.ui.mvi.MviViewModel
import com.infranova.one.feature.onboarding.domain.usecase.CompleteOnboardingUseCase
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val completeOnboarding: CompleteOnboardingUseCase,
) : MviViewModel<OnboardingState, OnboardingEvent, OnboardingEffect>(OnboardingState()) {
    override fun onEvent(event: OnboardingEvent) {
        when (event) {
            OnboardingEvent.Next -> if (currentState.isLastPage) finish() else setState { copy(page = page + 1) }
            OnboardingEvent.Skip -> finish()
        }
    }

    private fun finish() {
        viewModelScope.launch {
            completeOnboarding()
            sendEffect(OnboardingEffect.Finished)
        }
    }
}
