package com.infranova.one.core.datastore

import android.content.Context
import org.koin.core.module.Module
import org.koin.dsl.module

actual val dataStoreModule: Module =
    module {
        single<AppPreferences> {
            val path =
                get<Context>()
                    .applicationContext.filesDir
                    .resolve(PREFERENCES_FILE)
                    .absolutePath
            DataStoreAppPreferences(createDataStore(path))
        }
    }
