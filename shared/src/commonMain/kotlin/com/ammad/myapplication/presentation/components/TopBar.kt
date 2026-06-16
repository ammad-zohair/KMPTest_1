package com.ammad.myapplication.presentation.components

import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@Composable
fun TopBar(
    email: String,
    onLogout: () -> Unit,
) {
    TopAppBar(
        title = {
            Text("Welcome, $email")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
            titleContentColor = Color.Black,
            actionIconContentColor = Color.Black,
            navigationIconContentColor = Color.Black,
        ),
        actions = {
            IconButton(
                onClick = onLogout,
                shape = IconButtonDefaults.smallSquareShape,
            ) {
                Text(
                    style = TextStyle(
                        fontSize = 12.sp
                    ),
                    color = Color.Red,
                    text = "Logout"
                )
            }
        }
    )
}