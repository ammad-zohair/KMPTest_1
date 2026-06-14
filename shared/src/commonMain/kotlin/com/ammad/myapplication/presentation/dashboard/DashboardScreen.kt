package com.ammad.myapplication.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ammad.myapplication.domain.repository.Authenticator
import com.ammad.myapplication.navigation.Navigator
import com.ammad.myapplication.navigation.Screen
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

@Composable
fun DashboardScreen() {
    val authenticator = koinInject<Authenticator>()
    val navigator = koinInject<Navigator>()
    val scope = rememberCoroutineScope()

    val email = authenticator.currentUser?.email

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Welcome, ${email ?: "(unknown)"}")
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                scope.launch {
                    authenticator.signOut()
                    navigator.replaceTo(Screen.Login)
                }
            }
        ) {
            Text("Logout")
        }
    }
}
