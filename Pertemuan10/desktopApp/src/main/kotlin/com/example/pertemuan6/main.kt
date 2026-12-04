package com.example.pertemuan7

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Pertemuan5",
    ) {
        App()
    }
}
