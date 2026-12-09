package com.infranova.one.core.common.result

enum class ValidationError : AppError {
    EMPTY_NAME,
    INVALID_EMAIL,
    WEAK_PASSWORD,
    PASSWORD_MISMATCH,
}
