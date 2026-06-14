package com.ammad.myapplication.navigation

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

class Navigator {
    private val _events = Channel<NavigationEvent>(Channel.BUFFERED)
    val events: Flow<NavigationEvent> = _events.receiveAsFlow()

    suspend fun navigateTo(destination: Screen) {
        _events.send(NavigationEvent.NavigateTo(destination))
    }

    suspend fun replaceTo(destination: Screen) {
        _events.send(NavigationEvent.ReplaceTo(destination))
    }

    suspend fun goBack() {
        _events.send(NavigationEvent.Back)
    }
}

sealed class NavigationEvent {
    data class NavigateTo(val destination: Screen) : NavigationEvent()
    data class ReplaceTo(val destination: Screen) : NavigationEvent()
    data object Back : NavigationEvent()
}
