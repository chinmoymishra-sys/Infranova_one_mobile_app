package com.infranova.one.core.common.result

sealed interface DataError : AppError {
    enum class Network : DataError {
        NO_INTERNET,
        TIMEOUT,
        UNAUTHORIZED,
        FORBIDDEN,
        NOT_FOUND,
        SERVER,
        SERIALIZATION,
        UNKNOWN,
    }

    enum class Local : DataError { DISK_FULL, NOT_FOUND, UNKNOWN }
}
