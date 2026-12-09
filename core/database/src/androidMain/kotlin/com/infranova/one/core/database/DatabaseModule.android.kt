package com.infranova.one.core.database

import android.content.Context
import androidx.room.Room
import org.koin.core.module.Module
import org.koin.dsl.module

actual val databaseModule: Module =
    module {
        single {
            val context = get<Context>().applicationContext
            val path = context.getDatabasePath("app.db").absolutePath
            Room.databaseBuilder<AppDatabase>(context, path).buildAppDatabase()
        }
        userCacheDefinitions()
    }
