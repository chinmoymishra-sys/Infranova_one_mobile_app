package com.infranova.one.feature.auth.domain

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.ValidationError
import com.infranova.one.core.common.validation.Validators
import com.infranova.one.core.testing.testUser
import com.infranova.one.feature.auth.FakeAuthRepository
import com.infranova.one.feature.auth.domain.model.Credentials
import com.infranova.one.feature.auth.domain.model.Registration
import com.infranova.one.feature.auth.domain.usecase.LoginUseCase
import com.infranova.one.feature.auth.domain.usecase.RegisterUseCase
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class UseCaseTest {
    private val repository = FakeAuthRepository()
    private val login = LoginUseCase(repository, Validators())
    private val register = RegisterUseCase(repository, Validators())

    @Test
    fun invalidEmailNeverReachesTheRepository() =
        runTest {
            val result = login(Credentials("nope", "secret123"))
            assertEquals(AppResult.Failure(ValidationError.INVALID_EMAIL), result)
            assertEquals(0, repository.loginCalls)
        }

    @Test
    fun validCredentialsReturnTheUser() =
        runTest {
            assertEquals(AppResult.Success(testUser), login(Credentials("test@example.com", "secret123")))
        }

    @Test
    fun registrationRejectsMismatchedPasswords() =
        runTest {
            val result = register(Registration("A", "a@example.com", "secret123", "secret124"))
            assertEquals(AppResult.Failure(ValidationError.PASSWORD_MISMATCH), result)
        }
}
