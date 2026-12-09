package com.infranova.one.feature.auth

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.model.Session
import com.infranova.one.core.model.User
import com.infranova.one.core.testing.testUser
import com.infranova.one.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow

class FakeAuthRepository : AuthRepository {
    var result: AppResult<User, DataError> = AppResult.Success(testUser)
    var loginCalls = 0
        private set
    private val session = MutableStateFlow<Session?>(null)

    override suspend fun login(
        email: String,
        password: String,
    ): AppResult<User, DataError> {
        loginCalls++
        return result
    }

    override suspend fun register(
        name: String,
        email: String,
        password: String,
    ) = result

    override fun observeSession() = session

    override suspend fun logout() {
        session.value = null
    }
}
