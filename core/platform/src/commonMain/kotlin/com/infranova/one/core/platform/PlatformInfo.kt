package com.infranova.one.core.platform

data class PlatformInfo(
    val osName: String,
    val osVersion: String,
    val appVersion: String,
    /** Random per-install identifier is preferable to hardware IDs; wire one up when needed. */
    val deviceModel: String,
)
