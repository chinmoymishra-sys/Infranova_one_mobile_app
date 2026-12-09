package com.infranova.one.feature.onboarding.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.infranova.one.core.navigation.LoginRoute
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.OnboardingRoute
import com.infranova.one.feature.onboarding.presentation.OnboardingScreen

fun NavGraphBuilder.onboardingGraph(navigator: Navigator) {
    composable<OnboardingRoute> {
        OnboardingScreen(onFinished = { navigator.navigate(LoginRoute, clearBackStack = true) })
    }
}
