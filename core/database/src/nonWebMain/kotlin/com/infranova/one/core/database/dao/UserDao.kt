package com.infranova.one.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.infranova.one.core.database.entity.UserEntity

@Dao
interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    suspend fun current(): UserEntity?

    @Upsert
    suspend fun upsert(user: UserEntity)

    @Query("DELETE FROM users")
    suspend fun clear()
}
