package com.infranova.one.core.common.extensions

import com.infranova.one.core.common.result.AppResult
import com.infranova.one.core.common.result.DataError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

fun <T> Flow<T>.asResult(): Flow<AppResult<T, DataError>> =
    map<T, AppResult<T, DataError>> { AppResult.Success(it) }
        .catch { emit(AppResult.Failure(DataError.Local.UNKNOWN)) }
