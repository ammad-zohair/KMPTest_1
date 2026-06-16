package com.ammad.myapplication.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object Login : Screen()

    @Serializable
    data object Dashboard : Screen()

    @Serializable
    data object AddBook : Screen()
}
