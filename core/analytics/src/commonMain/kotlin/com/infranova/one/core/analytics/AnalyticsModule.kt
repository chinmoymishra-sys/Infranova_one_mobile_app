package com.infranova.one.core.analytics

import org.koin.dsl.module

val analyticsModule =
    module {
        single<Analytics> { LogAnalytics() }
        single<CrashReporter> { LogCrashReporter() }
    }
