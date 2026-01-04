package com.mysticbyte.newkotl

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.mysticbyte.newkotl.data.dBfactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "NewKotl",
    ) {
        App(dBfactory())
    }
}