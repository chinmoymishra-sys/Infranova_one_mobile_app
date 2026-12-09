package com.infranova.one.core.localization

import java.text.NumberFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Currency
import java.util.Locale

actual object Formatters {
    actual fun number(value: Double): String = NumberFormat.getNumberInstance(Locale.getDefault()).format(value)

    actual fun currency(
        value: Double,
        currencyCode: String,
    ): String =
        NumberFormat
            .getCurrencyInstance(Locale.getDefault())
            .apply { currency = Currency.getInstance(currencyCode) }
            .format(value)

    actual fun date(
        year: Int,
        month: Int,
        day: Int,
    ): String =
        DateTimeFormatter
            .ofLocalizedDate(FormatStyle.MEDIUM)
            .withLocale(Locale.getDefault())
            .format(LocalDate.of(year, month, day))
}
