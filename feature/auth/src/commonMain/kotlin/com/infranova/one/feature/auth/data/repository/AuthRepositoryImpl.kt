package com.infranova.one.feature.auth.data.repository

import com.infranova.one.core.common.dispatcher.DispatcherProvider
import com.infranova.one.core.common.logger.AppLogger
import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.model.Session
import com.infranova.one.core.model.User
import com.infranova.one.feature.auth.data.local.SessionLocalDataSource
import com.infranova.one.feature.auth.data.mapper.toModel
import com.infranova.one.feature.auth.data.remote.AuthApi
import com.infranova.one.feature.auth.data.remote.dto.LoginRequestDto
import com.infranova.one.feature.auth.data.remote.dto.LoginResponseDto
import com.infranova.one.feature.auth.data.remote.dto.RegisterRequestDto
import com.infranova.one.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val local: SessionLocalDataSource,
    private val dispatchers: DispatcherProvider,
) : AuthRepository {
    override suspend fun login(
        email: String,
        password: String,
    ): AppResult<User, DataError> = withContext(dispatchers.io) { persist(api.login(LoginRequestDto(email, password))) }

    override suspend fun register(
        name: String,
        email: String,
        password: String,
    ): AppResult<User, DataError> =
        withContext(dispatchers.io) { persist(api.register(RegisterRequestDto(name, email, password))) }

    override fun observeSession(): Flow<Session?> = local.observe().flowOn(dispatchers.io)

    override suspend fun logout() =
        withContext(dispatchers.io) {
            api.logout()
            local.clear()
        }

    private suspend fun persist(result: AppResult<LoginResponseDto, DataError.Network>): AppResult<User, DataError> =
        when (result) {
            is AppResult.Failure -> {
                result
            }

            is AppResult.Success -> {
                try {
                    val user = result.data.user.toModel()
                    local.start(user, result.data.tokens)
                    AppResult.Success(user)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    AppLogger.e("Could not store the session", e)
                    AppResult.Failure(DataError.Local.UNKNOWN)
                }
            }
        }
}
