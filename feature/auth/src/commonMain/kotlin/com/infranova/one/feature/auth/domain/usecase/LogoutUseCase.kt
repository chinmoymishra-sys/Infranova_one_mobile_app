package com.infranova.one.feature.auth.domain.usecase

import com.infranova.one.feature.auth.domain.repository.AuthRepository

class LogoutUseCase(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke() = repository.logout()
}
