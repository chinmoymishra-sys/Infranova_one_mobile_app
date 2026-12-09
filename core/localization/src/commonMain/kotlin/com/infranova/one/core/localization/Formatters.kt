package com.infranova.one.core.localization

/**
 * Locale-aware formatting using the app's currently selected locale.
 * Dates are passed as ISO-8601 calendar fields to keep this API platform neutral.
 */
expect object Formatters {
    fun number(value: Double): String

    fun currency(
        value: Double,
        currencyCode: String,
    ): String

    fun date(
        year: Int,
        month: Int,
        day: Int,
    ): String
}
