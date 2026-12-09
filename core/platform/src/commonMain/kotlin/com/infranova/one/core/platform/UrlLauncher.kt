package com.infranova.one.core.platform

interface UrlLauncher {
    fun open(url: String)
}

/** Only web links are opened, so untrusted input cannot trigger other URL schemes. */
internal fun isWebUrl(url: String): Boolean = url.startsWith("https://") || url.startsWith("http://")
