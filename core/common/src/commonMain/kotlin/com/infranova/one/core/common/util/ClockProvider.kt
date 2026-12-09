package com.infranova.one.core.common.util

import kotlin.time.Clock
import kotlin.time.Instant

fun interface ClockProvider {
    fun now(): Instant

    companion object {
        val System = ClockProvider { Clock.System.now() }
    }
}
