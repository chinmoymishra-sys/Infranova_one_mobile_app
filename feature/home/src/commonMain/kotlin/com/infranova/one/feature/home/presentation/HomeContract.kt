package com.infranova.one.feature.home.presentation

import com.infranova.one.core.model.User
import com.infranova.one.core.ui.mvi.UiEffect
import com.infranova.one.core.ui.mvi.UiEvent
import com.infranova.one.core.ui.mvi.UiState
import com.infranova.one.core.ui.util.UiText
import com.infranova.one.feature.home.domain.model.FeedItem

data class HomeState(
    val user: User? = null,
    val items: List<FeedItem> = emptyList(),
    val page: Int = 0,
    val hasMore: Boolean = true,
    val isLoading: Boolean = false,
    val error: UiText? = null,
) : UiState

sealed interface HomeEvent : UiEvent {
    data object LoadMore : HomeEvent
}

sealed interface HomeEffect : UiEffect
