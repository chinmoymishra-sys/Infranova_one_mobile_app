package com.infranova.one.core.ui.util

import com.infranova.one.core.common.result.AppError
import com.infranova.one.core.common.result.DataError
import com.infranova.one.core.common.result.ValidationError
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.error_disk_full
import com.infranova.one.core.localization.resources.error_empty_name
import com.infranova.one.core.localization.resources.error_forbidden
import com.infranova.one.core.localization.resources.error_invalid_email
import com.infranova.one.core.localization.resources.error_no_internet
import com.infranova.one.core.localization.resources.error_not_found
import com.infranova.one.core.localization.resources.error_password_mismatch
import com.infranova.one.core.localization.resources.error_serialization
import com.infranova.one.core.localization.resources.error_server
import com.infranova.one.core.localization.resources.error_timeout
import com.infranova.one.core.localization.resources.error_unauthorized
import com.infranova.one.core.localization.resources.error_unknown
import com.infranova.one.core.localization.resources.error_weak_password

/** Every typed error maps to a translated message. */
fun AppError.toUiText(): UiText =
    UiText.Resource(
        when (this) {
            DataError.Network.NO_INTERNET -> Res.string.error_no_internet
            DataError.Network.TIMEOUT -> Res.string.error_timeout
            DataError.Network.UNAUTHORIZED -> Res.string.error_unauthorized
            DataError.Network.FORBIDDEN -> Res.string.error_forbidden
            DataError.Network.NOT_FOUND, DataError.Local.NOT_FOUND -> Res.string.error_not_found
            DataError.Network.SERVER -> Res.string.error_server
            DataError.Network.SERIALIZATION -> Res.string.error_serialization
            DataError.Local.DISK_FULL -> Res.string.error_disk_full
            ValidationError.EMPTY_NAME -> Res.string.error_empty_name
            ValidationError.INVALID_EMAIL -> Res.string.error_invalid_email
            ValidationError.WEAK_PASSWORD -> Res.string.error_weak_password
            ValidationError.PASSWORD_MISMATCH -> Res.string.error_password_mismatch
            else -> Res.string.error_unknown
        },
    )
