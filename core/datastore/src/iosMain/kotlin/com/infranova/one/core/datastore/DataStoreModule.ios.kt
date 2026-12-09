package com.infranova.one.core.datastore

import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSHomeDirectory

actual val dataStoreModule: Module =
    module {
        single<AppPreferences> {
            DataStoreAppPreferences(createDataStore(NSHomeDirectory() + "/Documents/" + PREFERENCES_FILE))
        }
    }
