package com.infranova.one.core.platform

import org.koin.core.module.Module
import org.koin.dsl.module

internal expect val platformServicesModule: Module

val deviceModule: Module =
    module {
        includes(platformServicesModule)
        single<BiometricAuth> { UnavailableBiometricAuth() }
        single<FilePicker> { UnavailableFilePicker() }
        single { ImagePicker(get()) }
        single<AppReview> { NoOpAppReview() }
        single<PushService> { NoOpPushService() }
    }
