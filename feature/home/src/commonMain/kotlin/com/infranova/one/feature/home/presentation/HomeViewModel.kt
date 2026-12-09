package com.infranova.one.feature.home.presentation

import androidx.lifecycle.viewModelScope
import com.infranova.one.core.common.result.onFailure
import com.infranova.one.core.common.result.onSuccess
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.ui.mvi.MviViewModel
import com.infranova.one.core.ui.util.toUiText
import com.infranova.one.feature.home.domain.usecase.GetFeedPageUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    sessionProvider: SessionProvider,
    private val getFeedPage: GetFeedPageUseCase,
) : MviViewModel<HomeState, HomeEvent, HomeEffect>(HomeState()) {
    init {
        viewModelScope.launch {
            sessionProvider.observeSession().collect { setState { copy(user = it?.user) } }
        }
        loadMore()
    }

    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadMore -> loadMore()
        }
    }

    private fun loadMore() {
        if (currentState.isLoading || !currentState.hasMore) return
        setState { copy(isLoading = true, error = null) }
        viewModelScope.launch {
            getFeedPage(currentState.page + 1)
                .onSuccess { result ->
                    setState {
                        copy(
                            items = items + result.items,
                            page = result.page,
                            hasMore = result.hasMore,
                            isLoading = false,
                        )
                    }
                }.onFailure { setState { copy(isLoading = false, error = it.toUiText()) } }
        }
    }
}
