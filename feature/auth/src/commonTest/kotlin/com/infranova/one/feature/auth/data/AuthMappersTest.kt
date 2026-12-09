package com.infranova.one.feature.auth.data

import com.infranova.one.core.model.User
import com.infranova.one.feature.auth.data.mapper.toModel
import com.infranova.one.feature.auth.data.remote.dto.UserDto
import kotlin.test.Test
import kotlin.test.assertEquals

class AuthMappersTest {
    @Test
    fun mapsUserDtoToModel() {
        assertEquals(User("1", "Name", "n@example.com", "url"), UserDto("1", "Name", "n@example.com", "url").toModel())
    }
}
