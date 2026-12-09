package com.infranova.one.shared.navigation

import com.infranova.one.core.navigation.ProfileRoute
import com.infranova.one.core.navigation.Route
import com.infranova.one.core.navigation.SettingsRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Platform entry points call [open]; only the links listed in [resolve] are honoured. */
object DeepLinks {
    const val SCHEME = "infranovaone://"
    private val identifier = Regex("^[A-Za-z0-9_-]{1,64}$")

    private val mutablePending = MutableStateFlow<String?>(null)
    val pending: StateFlow<String?> = mutablePending.asStateFlow()

    fun open(uri: String) {
        mutablePending.value = uri
    }

    fun consume() {
        mutablePending.value = null
    }

    fun resolve(uri: String): Route? {
        if (!uri.startsWith(SCHEME)) return null
        val parts =
            uri
                .removePrefix(SCHEME)
                .substringBefore('?')
                .split('/')
                .filter { it.isNotEmpty() }
        return when {
            parts == listOf("settings") -> SettingsRoute
            parts.size == 2 && parts[0] == "profile" && identifier.matches(parts[1]) -> ProfileRoute(parts[1])
            else -> null
        }
    }
}
