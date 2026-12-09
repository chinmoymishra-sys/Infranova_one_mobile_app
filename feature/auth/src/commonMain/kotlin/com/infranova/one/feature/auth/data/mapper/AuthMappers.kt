package com.infranova.one.feature.auth.data.mapper

import com.infranova.one.core.model.User
import com.infranova.one.feature.auth.data.remote.dto.UserDto

fun UserDto.toModel(): User = User(id = id, name = name, email = email, avatarUrl = avatarUrl)
