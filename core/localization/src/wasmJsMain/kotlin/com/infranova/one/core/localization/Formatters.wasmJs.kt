@file:OptIn(ExperimentalWasmJsInterop::class)

package com.infranova.one.core.localization

private fun formatNumber(value: Double): String = js("new Intl.NumberFormat(navigator.languages[0]).format(value)")

private fun formatCurrency(
    value: Double,
    code: String,
): String = js("new Intl.NumberFormat(navigator.languages[0], { style: 'currency', currency: code }).format(value)")

private fun formatDate(
    year: Int,
    month: Int,
    day: Int,
): String =
    js(
        "new Intl.DateTimeFormat(navigator.languages[0], { dateStyle: 'medium' })" +
            ".format(new Date(year, month - 1, day))",
    )

actual object Formatters {
    actual fun number(value: Double): String = formatNumber(value)

    actual fun currency(
        value: Double,
        currencyCode: String,
    ): String = formatCurrency(value, currencyCode)

    actual fun date(
        year: Int,
        month: Int,
        day: Int,
    ): String = formatDate(year, month, day)
}
