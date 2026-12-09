package com.infranova.one.core.common.extensions

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun Instant.toLocalDate(zone: TimeZone = TimeZone.currentSystemDefault()): LocalDate = toLocalDateTime(zone).date
