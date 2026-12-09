package com.infranova.one.core.security

import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Browsers have no safe place for tokens in script-readable storage, so they are kept in memory
 * and the user signs in again after a reload. Prefer HttpOnly cookies for a production web app.
 */
private class InMemorySecureStorage : SecureStorage {
    private val values = mutableMapOf<String, String>()

    override suspend fun get(key: String): String? = values[key]

    override suspend fun put(
        key: String,
        value: String,
    ) {
        values[key] = value
    }

    override suspend fun remove(key: String) {
        values.remove(key)
    }
}

actual val securityModule: Module =
    module {
        single<SecureStorage> { InMemorySecureStorage() }
    }
