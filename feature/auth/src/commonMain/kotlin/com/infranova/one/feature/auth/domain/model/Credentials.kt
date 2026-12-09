package com.infranova.one.feature.auth.domain.model

data class Credentials(
    val email: String,
    val password: String,
)

data class Registration(
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String,
)
