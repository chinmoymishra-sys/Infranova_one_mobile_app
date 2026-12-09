package com.infranova.one.feature.auth.domain.usecase

import com.infranova.one.feature.auth.domain.repository.AuthRepository

class ObserveSessionUseCase(
    private val repository: AuthRepository,
) {
    operator fun invoke() = repository.observeSession()
}
