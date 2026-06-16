package com.ammad.myapplication.presentation.addBook

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ammad.myapplication.presentation.components.CustomButton
import com.ammad.myapplication.presentation.components.CustomTextField
import com.ammad.myapplication.presentation.dashboard.DashboardIntent
import com.ammad.myapplication.presentation.dashboard.DashboardState
import com.ammad.myapplication.presentation.dashboard.DashboardViewModel
import com.ammad.myapplication.presentation.login.LoginIntent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddBookScreen() {
    val viewModel = koinViewModel<AddBookViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    AddBookContent(state = state, onIntent = viewModel::onIntent)
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AddBookContent(
    state: AddBookState,
    onIntent: (AddBookIntent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CustomTextField(
            value = state.title,
            onValueChange = { onIntent(AddBookIntent.TitleChanged(it)) },
            label = "Title",
            enabled = !state.isSubmitting,
        )
        Spacer(Modifier.height(12.dp))
        CustomTextField(
            value = state.author,
            onValueChange = { onIntent(AddBookIntent.AuthorChanged(it)) },
            label = "Author",
            enabled = !state.isSubmitting,
        )
        Spacer(Modifier.height(12.dp))
        CustomTextField(
            value = state.year,
            onValueChange = { onIntent(AddBookIntent.YearChanged(it)) },
            label = "Published Year",
            enabled = !state.isSubmitting,
        )
        Spacer(Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            CustomButton(
                modifier = Modifier.weight(1f),
                buttonText = "Cancel",
                enabled = !state.isSubmitting,
                onClick = {
                    onIntent(AddBookIntent.Cancel)
                }

            )
            Spacer(Modifier.width(12.dp))
            CustomButton(
                modifier = Modifier.weight(1f),
                buttonText = if (state.isSubmitting) "Adding…" else "Add",
                enabled = !state.isSubmitting,
                onClick = {
                    onIntent(AddBookIntent.AddBook)
                }
            )
        }
    }
}