package com.ammad.myapplication.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    object Login
    @Serializable
    object Dashboard
}