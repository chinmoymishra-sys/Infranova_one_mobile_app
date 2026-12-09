package com.infranova.one.core.security

/** Storage for secrets such as auth tokens. */
interface SecureStorage {
    suspend fun get(key: String): String?

    suspend fun put(
        key: String,
        value: String,
    )

    suspend fun remove(key: String)
}
