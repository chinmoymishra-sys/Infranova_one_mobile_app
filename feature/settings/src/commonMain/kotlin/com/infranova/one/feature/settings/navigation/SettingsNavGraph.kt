package com.infranova.one.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.infranova.one.core.navigation.LoginRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.SettingsRoute
import com.infranova.one.feature.settings.presentation.SettingsScreen

fun NavGraphBuilder.settingsGraph(navigator: Navigator) {
    composable<SettingsRoute> {
        SettingsScreen(
            onBack = navigator::back,
            onLoggedOut = { navigator.navigate(LoginRoute, clearBackStack = true) },
        )
    }
}
