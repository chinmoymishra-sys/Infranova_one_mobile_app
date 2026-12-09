package com.infranova.one.desktop

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.infranova.one.shared.App
import com.infranova.one.shared.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Infranova One",
            state = rememberWindowState(size = DpSize(1100.dp, 760.dp)),
        ) {
            App()
        }
    }
}
