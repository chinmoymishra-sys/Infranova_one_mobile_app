package com.infranova.one.core.common.util

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun interface UuidGenerator {
    fun random(): String

    companion object {
        val Default = UuidGenerator { Uuid.random().toString() }
    }
}
