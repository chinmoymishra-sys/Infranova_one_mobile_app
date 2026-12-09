package com.infranova.one.core.navigation

import org.koin.dsl.module

val navigationModule =
    module {
        single<Navigator> { DefaultNavigator() }
    }
