package com.ammad.myapplication.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ammad.myapplication.domain.repository.AuthenticatorRepository
import com.ammad.myapplication.navigation.NavigationEvent
import com.ammad.myapplication.navigation.Navigator
import com.ammad.myapplication.navigation.Screen
import com.ammad.myapplication.presentation.addBook.AddBookScreen
import com.ammad.myapplication.presentation.dashboard.DashboardScreen
import com.ammad.myapplication.presentation.login.LoginScreen
import org.koin.compose.koinInject

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navigator = koinInject<Navigator>()
        val authenticatorRepository = koinInject<AuthenticatorRepository>()
        val navController = rememberNavController()

        val startDestination = remember {
            if (authenticatorRepository.currentUser != null) Screen.Dashboard else Screen.Login
        }

        LaunchedEffect(navController) {
            navigator.events.collect { event ->
                when (event) {
                    is NavigationEvent.NavigateTo ->
                        navController.navigate(event.destination)
                    is NavigationEvent.ReplaceTo ->
                        navController.navigate(event.destination) {
                            popUpTo(0) { inclusive = true }
                        }
                    NavigationEvent.Back ->
                        navController.popBackStack()
                }
            }
        }

        NavHost(
            navController = navController,
            startDestination = startDestination,
        ) {
            composable<Screen.Login> { LoginScreen() }
            composable<Screen.Dashboard> { DashboardScreen() }
            composable<Screen.AddBook> { AddBookScreen() }
        }
    }
}
