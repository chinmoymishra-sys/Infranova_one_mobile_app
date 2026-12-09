package com.infranova.one.core.localization

import platform.Foundation.NSCalendar
import platform.Foundation.NSDateComponents
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterMediumStyle
import platform.Foundation.NSLocale
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterCurrencyStyle
import platform.Foundation.NSNumberFormatterDecimalStyle
import platform.Foundation.NSUserDefaults
import platform.Foundation.currentLocale
import platform.Foundation.numberWithDouble

private fun appLocale(): NSLocale {
    val tag = (NSUserDefaults.standardUserDefaults.arrayForKey("AppleLanguages"))?.firstOrNull() as? String
    return if (tag == null) NSLocale.currentLocale else NSLocale(localeIdentifier = tag)
}

actual object Formatters {
    actual fun number(value: Double): String {
        val formatter = NSNumberFormatter()
        formatter.locale = appLocale()
        formatter.numberStyle = NSNumberFormatterDecimalStyle
        return formatter.stringFromNumber(NSNumber.numberWithDouble(value)) ?: value.toString()
    }

    actual fun currency(
        value: Double,
        currencyCode: String,
    ): String {
        val formatter = NSNumberFormatter()
        formatter.locale = appLocale()
        formatter.numberStyle = NSNumberFormatterCurrencyStyle
        formatter.currencyCode = currencyCode
        return formatter.stringFromNumber(NSNumber.numberWithDouble(value)) ?: value.toString()
    }

    actual fun date(
        year: Int,
        month: Int,
        day: Int,
    ): String {
        val components = NSDateComponents()
        components.year = year.toLong()
        components.month = month.toLong()
        components.day = day.toLong()
        val date = NSCalendar.currentCalendar.dateFromComponents(components) ?: return "$year-$month-$day"
        val formatter = NSDateFormatter()
        formatter.locale = appLocale()
        formatter.dateStyle = NSDateFormatterMediumStyle
        return formatter.stringFromDate(date)
    }
}
