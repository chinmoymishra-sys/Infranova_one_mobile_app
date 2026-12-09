package com.infranova.one.feature.auth.domain.repository

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.model.SessionProvider
import com.infranova.one.core.model.User

interface AuthRepository : SessionProvider {
    suspend fun login(
        email: String,
        password: String,
    ): AppResult<User, DataError>

    suspend fun register(
        name: String,
        email: String,
        password: String,
    ): AppResult<User, DataError>
}
