package com.infranova.one.core.localization

enum class AppLanguage(
    val tag: String,
    val isRtl: Boolean = false,
) {
    SYSTEM(""),
    EN("en"),
    ES("es"),
    HI("hi"),
    AR("ar", isRtl = true),
    ;

    companion object {
        fun fromTag(tag: String?): AppLanguage = entries.firstOrNull { it.tag == tag } ?: SYSTEM
    }
}
