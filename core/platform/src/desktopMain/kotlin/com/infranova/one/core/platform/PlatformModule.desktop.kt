package com.infranova.one.core.platform

import org.koin.core.module.Module
import org.koin.dsl.module
import java.awt.Desktop
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.net.URI

private class DesktopClipboard : ClipboardService {
    override fun copy(text: String) {
        Toolkit.getDefaultToolkit().systemClipboard.setContents(StringSelection(text), null)
    }
}

internal actual val platformServicesModule: Module =
    module {
        single {
            PlatformInfo(
                osName = System.getProperty("os.name"),
                osVersion = System.getProperty("os.version"),
                appVersion = System.getProperty("jpackage.app-version") ?: "dev",
                deviceModel = System.getProperty("os.arch"),
            )
        }
        single<ClipboardService> { DesktopClipboard() }
        // Desktop has no share sheet, so sharing copies to the clipboard.
        single<ShareService> {
            val clipboard = get<ClipboardService>()
            object : ShareService {
                override fun shareText(text: String) = clipboard.copy(text)
            }
        }
        single<UrlLauncher> {
            object : UrlLauncher {
                override fun open(url: String) {
                    if (isWebUrl(url) && Desktop.isDesktopSupported()) {
                        runCatching { Desktop.getDesktop().browse(URI(url)) }
                    }
                }
            }
        }
        single<HapticService> {
            object : HapticService {
                override fun tap() = Unit
            }
        }
    }
