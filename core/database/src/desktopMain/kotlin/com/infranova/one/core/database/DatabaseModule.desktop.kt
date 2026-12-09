package com.infranova.one.core.database

import androidx.room.Room
import org.koin.core.module.Module
import org.koin.dsl.module
import java.io.File

actual val databaseModule: Module =
    module {
        single {
            val dir = File(System.getProperty("user.home"), ".infranova-one").apply { mkdirs() }
            Room.databaseBuilder<AppDatabase>(File(dir, "app.db").absolutePath).buildAppDatabase()
        }
        userCacheDefinitions()
    }
