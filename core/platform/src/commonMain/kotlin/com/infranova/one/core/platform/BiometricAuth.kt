package com.infranova.one.core.platform

enum class BiometricResult { SUCCESS, FAILED, UNAVAILABLE }

/** Stub. Needs an Activity/LAContext host; implement when biometric login is built. */
interface BiometricAuth {
    suspend fun authenticate(reason: String): BiometricResult
}

class UnavailableBiometricAuth : BiometricAuth {
    override suspend fun authenticate(reason: String) = BiometricResult.UNAVAILABLE
}
