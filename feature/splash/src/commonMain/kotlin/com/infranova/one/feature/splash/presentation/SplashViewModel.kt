package com.infranova.one.feature.splash.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.infranova.one.core.common.logger.AppLogger
import com.infranova.one.feature.splash.domain.model.StartDestination
import com.infranova.one.feature.splash.domain.usecase.ResolveStartDestinationUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashViewModel(
    private val resolve: ResolveStartDestinationUseCase,
) : ViewModel() {
    private val mutableDestination = MutableStateFlow<StartDestination?>(null)
    val destination = mutableDestination.asStateFlow()

    init {
        viewModelScope.launch {
            mutableDestination.value =
                try {
                    resolve()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    // Unreadable local storage must not leave the app stuck on the splash screen.
                    AppLogger.e("Could not resolve the start destination", e)
                    StartDestination.LOGIN
                }
        }
    }
}
