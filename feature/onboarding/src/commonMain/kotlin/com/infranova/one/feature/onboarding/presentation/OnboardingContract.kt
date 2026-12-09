package com.infranova.one.feature.onboarding.presentation

import com.infranova.one.core.ui.mvi.UiEffect
import com.infranova.one.core.ui.mvi.UiEvent
import com.infranova.one.core.ui.mvi.UiState

const val ONBOARDING_PAGE_COUNT = 2

data class OnboardingState(
    val page: Int = 0,
) : UiState {
    val isLastPage: Boolean get() = page == ONBOARDING_PAGE_COUNT - 1
}

sealed interface OnboardingEvent : UiEvent {
    data object Next : OnboardingEvent

    data object Skip : OnboardingEvent
}

sealed interface OnboardingEffect : UiEffect {
    data object Finished : OnboardingEffect
}
