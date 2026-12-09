package com.infranova.one.feature.auth.data.remote

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.network.ApiEndpoints
import com.infranova.one.core.network.safeCall
import com.infranova.one.feature.auth.data.remote.dto.LoginRequestDto
import com.infranova.one.feature.auth.data.remote.dto.LoginResponseDto
import com.infranova.one.feature.auth.data.remote.dto.RegisterRequestDto
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

interface AuthApi {
    suspend fun login(request: LoginRequestDto): AppResult<LoginResponseDto, DataError.Network>

    suspend fun register(request: RegisterRequestDto): AppResult<LoginResponseDto, DataError.Network>

    suspend fun logout()
}

class KtorAuthApi(
    private val client: HttpClient,
) : AuthApi {
    override suspend fun login(request: LoginRequestDto): AppResult<LoginResponseDto, DataError.Network> =
        safeCall { client.post(ApiEndpoints.LOGIN) { setBody(request) } }

    override suspend fun register(request: RegisterRequestDto): AppResult<LoginResponseDto, DataError.Network> =
        safeCall { client.post(ApiEndpoints.REGISTER) { setBody(request) } }

    override suspend fun logout() {
        // Best effort: signing out locally must work while offline.
        safeCall<Unit> { client.post(ApiEndpoints.LOGOUT) }
    }
}
