package com.infranova.one.shared.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import com.infranova.one.core.navigation.NavigationEvent
import com.infranova.one.core.navigation.Navigator
import com.infranova.one.core.navigation.SplashRoute
import com.infranova.one.feature.auth.navigation.authGraph
import com.infranova.one.feature.home.navigation.homeGraph
import com.infranova.one.feature.onboarding.navigation.onboardingGraph
import com.infranova.one.feature.profile.navigation.profileGraph
import com.infranova.one.feature.settings.navigation.settingsGraph
import com.infranova.one.feature.splash.navigation.splashGraph
import org.koin.compose.koinInject

@Composable
fun AppNavGraph(
    navController: NavHostController,
    navigator: Navigator = koinInject(),
) {
    NavHost(navController = navController, startDestination = SplashRoute) {
        splashGraph(navigator)
        onboardingGraph(navigator)
        authGraph(navigator)
        homeGraph(navigator)
        profileGraph(navigator)
        settingsGraph(navigator)
    }
}

/** Applies navigation requests and pending deep links to the back stack. */
@Composable
fun NavigationEffects(
    navController: NavHostController,
    signedIn: Boolean,
    navigator: Navigator = koinInject(),
) {
    val entry by navController.currentBackStackEntryAsState()
    val ready = entry != null

    LaunchedEffect(navController, navigator, ready) {
        if (!ready) return@LaunchedEffect
        navigator.events.collect { event ->
            when (event) {
                NavigationEvent.Back -> {
                    navController.popBackStack()
                }

                is NavigationEvent.To -> {
                    if (navController.currentDestination?.hasRoute(event.route::class) != true) {
                        navController.navigate(event.route) {
                            if (event.clearBackStack) popUpTo(navController.graph.id) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                }
            }
        }
    }

    val pending by DeepLinks.pending.collectAsStateWithLifecycle()
    LaunchedEffect(pending, entry, signedIn) {
        val link = pending ?: return@LaunchedEffect
        val destination = entry?.destination ?: return@LaunchedEffect
        // Deep links wait until the splash screen is done and the user is signed in.
        if (!signedIn || destination.hasRoute(SplashRoute::class)) return@LaunchedEffect
        DeepLinks.consume()
        DeepLinks.resolve(link)?.let(navigator::navigate)
    }
}
