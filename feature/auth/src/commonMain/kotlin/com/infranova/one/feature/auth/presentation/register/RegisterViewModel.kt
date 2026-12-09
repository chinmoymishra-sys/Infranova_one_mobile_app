package com.infranova.one.feature.auth.presentation.register

import androidx.lifecycle.viewModelScope
import com.infranova.one.core.analytics.Analytics
import com.infranova.one.core.analytics.AnalyticsEvent
import com.infranova.one.core.common.result.onFailure
import com.infranova.one.core.common.result.onSuccess
import com.infranova.one.core.ui.mvi.MviViewModel
import com.infranova.one.core.ui.util.toUiText
import com.infranova.one.feature.auth.domain.model.Registration
import com.infranova.one.feature.auth.domain.usecase.RegisterUseCase
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val register: RegisterUseCase,
    private val analytics: Analytics,
) : MviViewModel<RegisterState, RegisterEvent, RegisterEffect>(RegisterState()) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.NameChanged -> setState { copy(name = event.value, error = null) }
            is RegisterEvent.EmailChanged -> setState { copy(email = event.value, error = null) }
            is RegisterEvent.PasswordChanged -> setState { copy(password = event.value, error = null) }
            is RegisterEvent.ConfirmPasswordChanged -> setState { copy(confirmPassword = event.value, error = null) }
            RegisterEvent.Submit -> submit()
        }
    }

    private fun submit() {
        if (currentState.isLoading) return
        setState { copy(isLoading = true, error = null) }
        viewModelScope.launch {
            val input = with(currentState) { Registration(name, email, password, confirmPassword) }
            register(input)
                .onSuccess { user ->
                    analytics.setUserId(user.id)
                    analytics.track(AnalyticsEvent("register"))
                    setState { copy(isLoading = false, password = "", confirmPassword = "") }
                    sendEffect(RegisterEffect.NavigateHome)
                }.onFailure { error -> setState { copy(isLoading = false, error = error.toUiText()) } }
        }
    }
}
