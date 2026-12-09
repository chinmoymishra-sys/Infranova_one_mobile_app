package com.infranova.one.core.common.extensions

fun String.initials(max: Int = 2): String =
    trim()
        .split(' ')
        .filter { it.isNotBlank() }
        .take(max)
        .joinToString("") { it.first().uppercase() }

fun String?.orDash(): String = if (isNullOrBlank()) "-" else this
