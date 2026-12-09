package com.infranova.one.core.navigation

import kotlinx.serialization.Serializable

/** Cross-feature route contracts. Features navigate to these, never to each other's code. */
sealed interface Route

@Serializable data object SplashRoute : Route

@Serializable data object OnboardingRoute : Route

@Serializable data object LoginRoute : Route

@Serializable data object RegisterRoute : Route

@Serializable data object HomeRoute : Route

@Serializable data class ProfileRoute(
    val userId: String,
) : Route

@Serializable data object SettingsRoute : Route
