@file:OptIn(ExperimentalComposeUiApi::class)

package com.infranova.one.web

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.infranova.one.shared.App
import com.infranova.one.shared.di.initKoin

fun main() {
    initKoin()
    ComposeViewport { App() }
}
