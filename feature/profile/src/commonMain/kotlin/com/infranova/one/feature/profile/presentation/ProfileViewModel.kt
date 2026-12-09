package com.infranova.one.feature.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.infranova.one.core.model.User
import com.infranova.one.feature.profile.domain.usecase.ObserveProfileUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface ProfileState {
    data object Loading : ProfileState

    data object NotFound : ProfileState

    data class Loaded(
        val user: User,
    ) : ProfileState
}

class ProfileViewModel(
    userId: String,
    observeProfile: ObserveProfileUseCase,
) : ViewModel() {
    val state: StateFlow<ProfileState> =
        observeProfile(userId)
            .map { user -> user?.let(ProfileState::Loaded) ?: ProfileState.NotFound }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileState.Loading)
}
