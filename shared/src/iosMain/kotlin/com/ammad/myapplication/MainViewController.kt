package com.ammad.myapplication

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.ammad.myapplication.di.initializeKoin
import com.ammad.myapplication.presentation.App

private val koinStarted: Unit by lazy { initializeKoin() }

fun MainViewController() = ComposeUIViewController {
    remember { koinStarted }
    App()
}
