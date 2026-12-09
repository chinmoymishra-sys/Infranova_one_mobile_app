package com.infranova.one.core.platform

/** Stub. Implement with FCM / APNs when push notifications are needed. */
interface PushService {
    suspend fun deviceToken(): String?
}

class NoOpPushService : PushService {
    override suspend fun deviceToken(): String? = null
}
