package com.infranova.one.core.common.result

sealed interface AppResult<out T, out E : AppError> {
    data class Success<T>(
        val data: T,
    ) : AppResult<T, Nothing>

    data class Failure<E : AppError>(
        val error: E,
    ) : AppResult<Nothing, E>
}

inline fun <T, E : AppError, R> AppResult<T, E>.map(transform: (T) -> R): AppResult<R, E> =
    when (this) {
        is AppResult.Success -> AppResult.Success(transform(data))
        is AppResult.Failure -> this
    }

inline fun <T, E : AppError> AppResult<T, E>.onSuccess(block: (T) -> Unit): AppResult<T, E> {
    if (this is AppResult.Success) block(data)
    return this
}

inline fun <T, E : AppError> AppResult<T, E>.onFailure(block: (E) -> Unit): AppResult<T, E> {
    if (this is AppResult.Failure) block(error)
    return this
}
