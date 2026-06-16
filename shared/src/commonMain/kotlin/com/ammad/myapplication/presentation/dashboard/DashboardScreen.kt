package com.ammad.myapplication.presentation.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ammad.myapplication.presentation.components.EmptyView
import com.ammad.myapplication.presentation.components.FloatingActionButton
import com.ammad.myapplication.presentation.components.ItemCard
import com.ammad.myapplication.presentation.components.TopBar
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DashboardScreen() {
    val viewModel = koinViewModel<DashboardViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()

    DashboardContent(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun DashboardContent(
    state: DashboardState,
    onIntent: (DashboardIntent) -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopBar(
                email = state.email,
                onLogout = { onIntent(DashboardIntent.Logout) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onAddClick = { onIntent(DashboardIntent.AddBook) }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AnimatedVisibility(visible = state.booksListing.isEmpty()) {
                EmptyView()
            }
            AnimatedVisibility(visible = state.booksListing.isNotEmpty()) {
                LazyColumn {
                    items(state.booksListing.size) { index ->
                        ItemCard(state.booksListing[index])
                    }
                }
            }
        }
    }
}
