package com.infranova.one.core.platform

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import org.koin.core.module.Module
import org.koin.dsl.module

private fun Context.startExternal(intent: Intent) {
    runCatching { startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
}

internal actual val platformServicesModule: Module =
    module {
        single {
            val context = get<Context>()
            PlatformInfo(
                osName = "Android",
                osVersion = Build.VERSION.RELEASE,
                appVersion =
                    context.packageManager
                        .getPackageInfo(context.packageName, 0)
                        .versionName
                        .orEmpty(),
                deviceModel = Build.MODEL,
            )
        }
        single<ShareService> {
            val context = get<Context>()
            object : ShareService {
                override fun shareText(text: String) {
                    val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
                    context.startExternal(Intent.createChooser(send, null))
                }
            }
        }
        single<ClipboardService> {
            val context = get<Context>()
            object : ClipboardService {
                override fun copy(text: String) {
                    context
                        .getSystemService(ClipboardManager::class.java)
                        .setPrimaryClip(ClipData.newPlainText(null, text))
                }
            }
        }
        single<UrlLauncher> {
            val context = get<Context>()
            object : UrlLauncher {
                override fun open(url: String) {
                    if (isWebUrl(url)) context.startExternal(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            }
        }
        single<HapticService> {
            val context = get<Context>()
            object : HapticService {
                @Suppress("DEPRECATION")
                override fun tap() {
                    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
                    vibrator.vibrate(VibrationEffect.createOneShot(20, VibrationEffect.DEFAULT_AMPLITUDE))
                }
            }
        }
    }
