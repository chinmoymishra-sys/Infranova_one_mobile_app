package com.infranova.one.core.database

import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.infranova.one.core.database.dao.UserDao
import com.infranova.one.core.database.entity.UserEntity
import com.infranova.one.core.model.User
import kotlinx.coroutines.Dispatchers
import org.koin.core.module.Module

internal class RoomUserCache(
    private val dao: UserDao,
) : UserCache {
    override suspend fun get(): User? = dao.current()?.let { User(it.id, it.name, it.email, it.avatarUrl) }

    override suspend fun save(user: User) {
        dao.clear()
        dao.upsert(UserEntity(user.id, user.name, user.email, user.avatarUrl))
    }

    override suspend fun clear() = dao.clear()
}

internal fun RoomDatabase.Builder<AppDatabase>.buildAppDatabase(): AppDatabase =
    setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.Default)
        .build()

internal fun Module.userCacheDefinitions() {
    single { get<AppDatabase>().userDao() }
    single<UserCache> { RoomUserCache(get()) }
}
