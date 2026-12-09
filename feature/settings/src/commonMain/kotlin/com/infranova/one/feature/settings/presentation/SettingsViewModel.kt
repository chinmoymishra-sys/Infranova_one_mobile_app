package com.infranova.one.feature.settings.presentation

import androidx.lifecycle.viewModelScope
import com.infranova.one.core.analytics.Analytics
import com.infranova.one.core.config.AppConfig
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.ui.mvi.MviViewModel
import com.infranova.one.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository,
    private val sessionProvider: SessionProvider,
    private val analytics: Analytics,
    config: AppConfig,
) : MviViewModel<SettingsState, SettingsEvent, SettingsEffect>(
        SettingsState(versionName = config.versionName, environment = config.environment.name),
    ) {
    init {
        viewModelScope.launch {
            repository.settings.collect { setState { copy(settings = it) } }
        }
    }

    override fun onEvent(event: SettingsEvent) {
        when (event) {
            is SettingsEvent.ThemeSelected -> {
                viewModelScope.launch { repository.setTheme(event.theme) }
            }

            is SettingsEvent.LanguageSelected -> {
                viewModelScope.launch { repository.setLanguage(event.tag) }
            }

            is SettingsEvent.DynamicColorChanged -> {
                viewModelScope.launch { repository.setDynamicColor(event.enabled) }
            }

            SettingsEvent.LogoutClicked -> {
                setState { copy(confirmLogout = true) }
            }

            SettingsEvent.LogoutDismissed -> {
                setState { copy(confirmLogout = false) }
            }

            SettingsEvent.LogoutConfirmed -> {
                logout()
            }
        }
    }

    private fun logout() {
        setState { copy(confirmLogout = false) }
        viewModelScope.launch {
            sessionProvider.logout()
            analytics.setUserId(null)
            sendEffect(SettingsEffect.LoggedOut)
        }
    }
}
