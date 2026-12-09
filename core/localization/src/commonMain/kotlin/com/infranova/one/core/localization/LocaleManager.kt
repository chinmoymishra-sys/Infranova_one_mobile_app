package com.infranova.one.core.localization

/** Helpers for reading and validating the selected language. */
object LocaleManager {
    val supported: List<AppLanguage> = AppLanguage.entries

    fun fromStoredTag(tag: String?): AppLanguage = AppLanguage.fromTag(tag)

    fun isRtl(language: AppLanguage): Boolean = language.isRtl
}
