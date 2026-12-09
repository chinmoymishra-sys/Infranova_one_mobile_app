package com.infranova.one.feature.auth.domain.usecase

import com.infranova.one.core.common.result.AppError
import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.ValidationError
import com.infranova.one.core.common.validation.Validators
import com.infranova.one.core.model.User
import com.infranova.one.feature.auth.domain.model.Registration
import com.infranova.one.feature.auth.domain.repository.AuthRepository

class RegisterUseCase(
    private val repository: AuthRepository,
    private val validators: Validators,
) {
    suspend operator fun invoke(input: Registration): AppResult<User, AppError> {
        val error =
            when {
                input.name.isBlank() -> ValidationError.EMPTY_NAME
                !validators.isEmail(input.email) -> ValidationError.INVALID_EMAIL
                !validators.isStrongPassword(input.password) -> ValidationError.WEAK_PASSWORD
                input.password != input.confirmPassword -> ValidationError.PASSWORD_MISMATCH
                else -> null
            }
        return if (error != null) {
            AppResult.Failure(error)
        } else {
            repository.register(input.name.trim(), input.email.trim(), input.password)
        }
    }
}
