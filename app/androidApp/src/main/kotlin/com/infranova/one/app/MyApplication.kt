package com.infranova.one.app

import android.app.Application
import com.infranova.one.shared.di.initKoin
import org.koin.android.ext.koin.androidContext

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin { androidContext(this@MyApplication) }
        // Initialise a crash-reporting SDK here once one is chosen (see core:analytics).
    }
}
