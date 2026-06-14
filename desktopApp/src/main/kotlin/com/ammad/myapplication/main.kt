package com.ammad.myapplication

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.ammad.myapplication.di.initializeKoin
import com.ammad.myapplication.presentation.App
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.initialize

fun main() {
    Firebase.initialize(context = Unit)
    initializeKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "KMPTest",
        ) {
            App()
        }
    }
}
