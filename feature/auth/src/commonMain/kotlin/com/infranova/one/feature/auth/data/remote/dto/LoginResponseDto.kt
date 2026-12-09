package com.infranova.one.feature.auth.data.remote.dto

import com.infranova.one.core.network.dto.TokenDto
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    val user: UserDto,
    val tokens: TokenDto,
)

@Serializable
data class UserDto(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null,
)
