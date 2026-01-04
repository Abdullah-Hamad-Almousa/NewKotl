package com.mysticbyte.newkotl

import androidx.compose.ui.window.ComposeUIViewController
import com.mysticbyte.newkotl.data.dBfactory

fun MainViewController() = ComposeUIViewController { App(dBfactory()) }