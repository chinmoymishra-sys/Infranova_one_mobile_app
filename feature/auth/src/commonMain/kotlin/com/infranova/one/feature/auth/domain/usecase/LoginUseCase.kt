package com.infranova.one.feature.auth.domain.usecase

import com.infranova.one.core.common.result.AppError
import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.ValidationError
import com.infranova.one.core.common.validation.Validators
import com.infranova.one.core.model.User
import com.infranova.one.feature.auth.domain.model.Credentials
import com.infranova.one.feature.auth.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository,
    private val validators: Validators,
) {
    suspend operator fun invoke(credentials: Credentials): AppResult<User, AppError> =
        when {
            !validators.isEmail(credentials.email) -> AppResult.Failure(ValidationError.INVALID_EMAIL)
            credentials.password.isBlank() -> AppResult.Failure(ValidationError.WEAK_PASSWORD)
            else -> repository.login(credentials.email.trim(), credentials.password)
        }
}
