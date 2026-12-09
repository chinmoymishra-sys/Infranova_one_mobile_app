package com.infranova.one.feature.auth.data.remote

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.common.util.UuidGenerator
import com.infranova.one.core.network.dto.TokenDto
import com.infranova.one.feature.auth.data.remote.dto.LoginRequestDto
import com.infranova.one.feature.auth.data.remote.dto.LoginResponseDto
import com.infranova.one.feature.auth.data.remote.dto.RegisterRequestDto
import com.infranova.one.feature.auth.data.remote.dto.UserDto
import kotlinx.coroutines.delay

/** Dev-only stand-in until the real API exists. Accepts any valid input. */
class FakeAuthApi(
    private val uuid: UuidGenerator = UuidGenerator.Default,
) : AuthApi {
    override suspend fun login(request: LoginRequestDto) =
        respond(request.email.substringBefore('@').replaceFirstChar { it.uppercase() }, request.email)

    override suspend fun register(request: RegisterRequestDto) = respond(request.name, request.email)

    override suspend fun logout() = Unit

    private suspend fun respond(
        name: String,
        email: String,
    ): AppResult<LoginResponseDto, DataError.Network> {
        delay(400)
        return AppResult.Success(
            LoginResponseDto(
                user = UserDto(id = uuid.random(), name = name, email = email),
                tokens = TokenDto(accessToken = uuid.random(), refreshToken = uuid.random()),
            ),
        )
    }
}
