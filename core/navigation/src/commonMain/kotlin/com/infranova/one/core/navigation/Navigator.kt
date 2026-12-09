package com.infranova.one.core.navigation

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

interface Navigator {
    val events: Flow<NavigationEvent>

    fun navigate(
        route: Route,
        clearBackStack: Boolean = false,
    )

    fun back()
}

class DefaultNavigator : Navigator {
    private val channel = Channel<NavigationEvent>(Channel.BUFFERED)
    override val events: Flow<NavigationEvent> = channel.receiveAsFlow()

    override fun navigate(
        route: Route,
        clearBackStack: Boolean,
    ) {
        channel.trySend(NavigationEvent.To(route, clearBackStack))
    }

    override fun back() {
        channel.trySend(NavigationEvent.Back)
    }
}
