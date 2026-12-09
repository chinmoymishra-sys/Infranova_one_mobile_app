package com.infranova.one.core.ui.util

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

/** Text a ViewModel can hold without resolving it, so it follows the selected language. */
sealed interface UiText {
    data class Dynamic(
        val value: String,
    ) : UiText

    data class Resource(
        val res: StringResource,
        val args: List<Any> = emptyList(),
    ) : UiText

    @Composable
    fun asString(): String =
        when (this) {
            is Dynamic -> value
            is Resource -> stringResource(res, *args.toTypedArray())
        }

    suspend fun resolve(): String =
        when (this) {
            is Dynamic -> value
            is Resource -> getString(res, *args.toTypedArray())
        }
}
