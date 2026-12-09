package com.infranova.one.feature.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.infranova.one.core.navigation.HomeRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.ProfileRoute
import com.infranova.one.core.navigation.SettingsRoute
import com.infranova.one.feature.home.presentation.HomeScreen

fun NavGraphBuilder.homeGraph(navigator: Navigator) {
    composable<HomeRoute> {
        HomeScreen(
            onProfile = { navigator.navigate(ProfileRoute(it)) },
            onSettings = { navigator.navigate(SettingsRoute) },
        )
    }
}
