package com.infranova.one.core.common.validation

class Validators {
    private val email = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val phone = Regex("^\\+?[0-9]{7,15}$")

    fun isEmail(value: String): Boolean = email.matches(value.trim())

    fun isPhone(value: String): Boolean = phone.matches(value.replace(" ", ""))

    /** At least 8 characters with one letter and one digit. */
    fun isStrongPassword(value: String): Boolean =
        value.length >= 8 && value.any { it.isLetter() } && value.any { it.isDigit() }
}
