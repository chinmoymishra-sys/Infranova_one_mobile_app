package com.infranova.one.feature.auth.presentation.login

import androidx.lifecycle.viewModelScope
import com.infranova.one.core.analytics.Analytics
import com.infranova.one.core.analytics.AnalyticsEvent
import com.infranova.one.core.common.result.onFailure
import com.infranova.one.core.common.result.onSuccess
import com.infranova.one.core.ui.mvi.MviViewModel
import com.infranova.one.core.ui.util.toUiText
import com.infranova.one.feature.auth.domain.model.Credentials
import com.infranova.one.feature.auth.domain.usecase.LoginUseCase
import kotlinx.coroutines.launch

class LoginViewModel(
    private val login: LoginUseCase,
    private val analytics: Analytics,
) : MviViewModel<LoginState, LoginEvent, LoginEffect>(LoginState()) {
    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> setState { copy(email = event.value, error = null) }
            is LoginEvent.PasswordChanged -> setState { copy(password = event.value, error = null) }
            LoginEvent.Submit -> submit()
        }
    }

    private fun submit() {
        if (currentState.isLoading) return
        setState { copy(isLoading = true, error = null) }
        viewModelScope.launch {
            login(Credentials(currentState.email, currentState.password))
                .onSuccess { user ->
                    analytics.setUserId(user.id)
                    analytics.track(AnalyticsEvent("login"))
                    setState { copy(isLoading = false, password = "") }
                    sendEffect(LoginEffect.NavigateHome)
                }.onFailure { error -> setState { copy(isLoading = false, error = error.toUiText()) } }
        }
    }
}
