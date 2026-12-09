package com.infranova.one.core.model

data class Page<T>(
    val items: List<T>,
    val page: Int,
    val hasMore: Boolean,
)
