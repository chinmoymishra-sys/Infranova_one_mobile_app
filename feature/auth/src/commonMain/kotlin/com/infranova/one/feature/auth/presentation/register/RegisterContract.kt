package com.infranova.one.feature.auth.presentation.register

import com.infranova.one.core.ui.mvi.UiEffect
import com.infranova.one.core.ui.mvi.UiEvent
import com.infranova.one.core.ui.mvi.UiState
import com.infranova.one.core.ui.util.UiText

data class RegisterState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val error: UiText? = null,
) : UiState

sealed interface RegisterEvent : UiEvent {
    data class NameChanged(
        val value: String,
    ) : RegisterEvent

    data class EmailChanged(
        val value: String,
    ) : RegisterEvent

    data class PasswordChanged(
        val value: String,
    ) : RegisterEvent

    data class ConfirmPasswordChanged(
        val value: String,
    ) : RegisterEvent

    data object Submit : RegisterEvent
}

sealed interface RegisterEffect : UiEffect {
    data object NavigateHome : RegisterEffect
}
