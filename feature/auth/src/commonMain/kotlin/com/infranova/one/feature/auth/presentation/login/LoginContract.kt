package com.infranova.one.feature.auth.presentation.login

import com.infranova.one.core.ui.mvi.UiEffect
import com.infranova.one.core.ui.mvi.UiEvent
import com.infranova.one.core.ui.mvi.UiState
import com.infranova.one.core.ui.util.UiText

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: UiText? = null,
) : UiState

sealed interface LoginEvent : UiEvent {
    data class EmailChanged(
        val value: String,
    ) : LoginEvent

    data class PasswordChanged(
        val value: String,
    ) : LoginEvent

    data object Submit : LoginEvent
}

sealed interface LoginEffect : UiEffect {
    data object NavigateHome : LoginEffect
}
