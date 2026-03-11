package com.smartfix.auto.guide.util

import java.util.Locale

object LocaleHelper {
    val JAPANESE: Locale = Locale.JAPANESE
    val DEFAULT_LOCALE: Locale = JAPANESE

    fun isJapanese(locale: Locale): Boolean {
        return locale.language == "ja"
    }
}
