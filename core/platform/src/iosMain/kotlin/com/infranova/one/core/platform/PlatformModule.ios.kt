package com.infranova.one.core.platform

import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSBundle
import platform.Foundation.NSURL
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice
import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle
import platform.UIKit.UIPasteboard

internal actual val platformServicesModule: Module =
    module {
        single {
            val version = NSBundle.mainBundle.objectForInfoDictionaryKey("CFBundleShortVersionString") as? String
            PlatformInfo(
                osName = UIDevice.currentDevice.systemName,
                osVersion = UIDevice.currentDevice.systemVersion,
                appVersion = version.orEmpty(),
                deviceModel = UIDevice.currentDevice.model,
            )
        }
        single<ClipboardService> {
            object : ClipboardService {
                override fun copy(text: String) {
                    UIPasteboard.generalPasteboard.string = text
                }
            }
        }
        single<ShareService> {
            object : ShareService {
                override fun shareText(text: String) {
                    val controller =
                        UIActivityViewController(
                            activityItems = listOf(text),
                            applicationActivities = null,
                        )
                    val root = UIApplication.sharedApplication.keyWindow?.rootViewController
                    root?.presentViewController(controller, animated = true, completion = null)
                }
            }
        }
        single<UrlLauncher> {
            object : UrlLauncher {
                override fun open(url: String) {
                    if (!isWebUrl(url)) return
                    val nsUrl = NSURL.URLWithString(url) ?: return
                    val options = emptyMap<Any?, Any>()
                    UIApplication.sharedApplication.openURL(nsUrl, options = options, completionHandler = null)
                }
            }
        }
        single<HapticService> {
            object : HapticService {
                override fun tap() {
                    UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleLight).impactOccurred()
                }
            }
        }
    }
