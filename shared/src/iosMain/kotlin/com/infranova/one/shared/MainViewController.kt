package com.infranova.one.shared

import androidx.compose.ui.window.ComposeUIViewController
import com.infranova.one.shared.di.initKoin
import com.infranova.one.shared.navigation.DeepLinks
import platform.UIKit.UIViewController

@Suppress("FunctionName", "unused") // called from Swift
fun MainViewController(): UIViewController = ComposeUIViewController { App() }

@Suppress("unused") // called from Swift
fun startKoinIos() = initKoin()

@Suppress("unused") // called from Swift
fun openDeepLink(url: String) = DeepLinks.open(url)
