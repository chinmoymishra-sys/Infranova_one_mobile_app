package com.infranova.one.core.database

import com.infranova.one.core.model.User
import org.koin.core.module.Module
import org.koin.dsl.module

private class InMemoryUserCache : UserCache {
    private var user: User? = null

    override suspend fun get(): User? = user

    override suspend fun save(user: User) {
        this.user = user
    }

    override suspend fun clear() {
        user = null
    }
}

actual val databaseModule: Module =
    module {
        single<UserCache> { InMemoryUserCache() }
    }
