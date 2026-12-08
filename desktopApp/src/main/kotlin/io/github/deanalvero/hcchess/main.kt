package io.github.deanalvero.hcchess

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "HorizontalCylinderChess",
    ) {
        App()
    }
}
