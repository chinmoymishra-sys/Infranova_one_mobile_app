package com.infranova.one.shared.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.infranova.one.core.config.FeatureFlags
import com.infranova.one.core.config.RemoteConfig
import com.infranova.one.core.datastore.AppPreferences
import com.infranova.one.core.designsystem.theme.ThemeMode
import com.infranova.one.core.localization.AppLanguage
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.navigation.LoginRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.shared.di.CurrentLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class Gate { NONE, FORCE_UPDATE, MAINTENANCE }

data class AppState(
    val themeMode: ThemeMode,
    val language: AppLanguage,
    val dynamicColor: Boolean,
    val signedIn: Boolean,
    val gate: Gate,
)

class AppViewModel(
    preferences: AppPreferences,
    sessionProvider: SessionProvider,
    private val navigator: Navigator,
    private val remoteConfig: RemoteConfig,
    private val featureFlags: FeatureFlags,
    currentLanguage: CurrentLanguage,
) : ViewModel() {
    private val gate = MutableStateFlow(currentGate())
    private var wasSignedIn = false

    private val signedIn =
        sessionProvider
            .observeSession()
            .map { it != null }
            .onEach { isSignedIn ->
                // Covers an expired session as well as an explicit sign-out.
                if (wasSignedIn && !isSignedIn) navigator.navigate(LoginRoute, clearBackStack = true)
                wasSignedIn = isSignedIn
            }

    val state: StateFlow<AppState?> =
        combine(preferences.preferences, signedIn, gate) { stored, isSignedIn, gate ->
            currentLanguage.tag = stored.languageTag
            AppState(
                themeMode = ThemeMode.entries.firstOrNull { it.name == stored.themeMode } ?: ThemeMode.SYSTEM,
                language = AppLanguage.fromTag(stored.languageTag),
                dynamicColor = stored.dynamicColor,
                signedIn = isSignedIn,
                gate = gate,
            )
        }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    init {
        viewModelScope.launch {
            remoteConfig.refresh()
            gate.value = currentGate()
        }
    }

    private fun currentGate(): Gate =
        when {
            featureFlags.maintenanceMode -> Gate.MAINTENANCE
            featureFlags.forceUpdate -> Gate.FORCE_UPDATE
            else -> Gate.NONE
        }
}
