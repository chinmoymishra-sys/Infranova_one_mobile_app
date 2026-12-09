@file:OptIn(ExperimentalWasmJsInterop::class)

package com.infranova.one.core.platform

import org.koin.core.module.Module
import org.koin.dsl.module

private fun userAgent(): String = js("navigator.userAgent")

private fun writeClipboard(text: String): Unit = js("{ navigator.clipboard && navigator.clipboard.writeText(text); }")

private fun openWindow(url: String): Unit = js("{ window.open(url, '_blank', 'noopener,noreferrer'); }")

internal actual val platformServicesModule: Module =
    module {
        single { PlatformInfo(osName = "Web", osVersion = "", appVersion = "web", deviceModel = userAgent()) }
        single<ClipboardService> {
            object : ClipboardService {
                override fun copy(text: String) = writeClipboard(text)
            }
        }
        single<ShareService> {
            object : ShareService {
                override fun shareText(text: String) = writeClipboard(text)
            }
        }
        single<UrlLauncher> {
            object : UrlLauncher {
                override fun open(url: String) {
                    if (isWebUrl(url)) openWindow(url)
                }
            }
        }
        single<HapticService> {
            object : HapticService {
                override fun tap() = Unit
            }
        }
    }
