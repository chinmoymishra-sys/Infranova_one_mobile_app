package com.infranova.one.feature.auth.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.infranova.one.core.navigation.HomeRoute
import com.infranova.one.core.navigation.LoginRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.RegisterRoute
import com.infranova.one.feature.auth.presentation.login.LoginScreen
import com.infranova.one.feature.auth.presentation.register.RegisterScreen

fun NavGraphBuilder.authGraph(navigator: Navigator) {
    composable<LoginRoute> {
        LoginScreen(
            onLoggedIn = { navigator.navigate(HomeRoute, clearBackStack = true) },
            onRegister = { navigator.navigate(RegisterRoute) },
        )
    }
    composable<RegisterRoute> {
        RegisterScreen(
            onRegistered = { navigator.navigate(HomeRoute, clearBackStack = true) },
            onBackToLogin = navigator::back,
        )
    }
}
