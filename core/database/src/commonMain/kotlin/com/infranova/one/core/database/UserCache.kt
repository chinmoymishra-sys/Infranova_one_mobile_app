package com.infranova.one.core.database

import com.infranova.one.core.model.User

/**
 * Offline cache of the signed-in user. Backed by Room on Android, iOS and Desktop,
 * and by memory on web. Entities stay inside this module.
 */
interface UserCache {
    suspend fun get(): User?

    suspend fun save(user: User)

    suspend fun clear()
}
