package com.infranova.one.core.database

import androidx.room.Room
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSHomeDirectory

actual val databaseModule: Module =
    module {
        single {
            Room.databaseBuilder<AppDatabase>(NSHomeDirectory() + "/Documents/app.db").buildAppDatabase()
        }
        userCacheDefinitions()
    }
