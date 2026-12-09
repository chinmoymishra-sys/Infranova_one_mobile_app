package com.infranova.one.core.datastore

import org.koin.core.module.Module
import org.koin.dsl.module
import java.io.File

actual val dataStoreModule: Module =
    module {
        single<AppPreferences> {
            val dir = File(System.getProperty("user.home"), ".infranova-one").apply { mkdirs() }
            DataStoreAppPreferences(createDataStore(File(dir, PREFERENCES_FILE).absolutePath))
        }
    }
