package com.infranova.one.feature.splash.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.infranova.one.core.navigation.HomeRoute
import com.infranova.one.core.navigation.LoginRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.OnboardingRoute
import com.infranova.one.core.navigation.SplashRoute
import com.infranova.one.feature.splash.domain.model.StartDestination
import com.infranova.one.feature.splash.presentation.SplashScreen

fun NavGraphBuilder.splashGraph(navigator: Navigator) {
    composable<SplashRoute> {
        SplashScreen(
            onResolved = { destination ->
                val route =
                    when (destination) {
                        StartDestination.ONBOARDING -> OnboardingRoute
                        StartDestination.LOGIN -> LoginRoute
                        StartDestination.HOME -> HomeRoute
                    }
                navigator.navigate(route, clearBackStack = true)
            },
        )
    }
}
