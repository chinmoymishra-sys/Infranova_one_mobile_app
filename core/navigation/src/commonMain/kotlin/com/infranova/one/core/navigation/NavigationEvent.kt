package com.infranova.one.core.navigation

sealed interface NavigationEvent {
    /** @param clearBackStack remove every previous destination (e.g. after login/logout). */
    data class To(
        val route: Route,
        val clearBackStack: Boolean = false,
    ) : NavigationEvent

    data object Back : NavigationEvent
}
