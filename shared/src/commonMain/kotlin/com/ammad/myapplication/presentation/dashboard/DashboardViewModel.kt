package com.ammad.myapplication.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ammad.myapplication.domain.model.Book
import com.ammad.myapplication.domain.repository.AuthenticatorRepository
import com.ammad.myapplication.domain.repository.BookRepository
import com.ammad.myapplication.navigation.Navigator
import com.ammad.myapplication.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardState(
    val email: String = "unknown",
    val booksListing: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface DashboardIntent {
    data object AddBook : DashboardIntent
    data class FetchBooks(val userId: String? = null) : DashboardIntent
    data object Logout : DashboardIntent
}

class DashboardViewModel(
    private val authenticatorRepository: AuthenticatorRepository,
    private val navigator: Navigator,
    private val repo: BookRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        _state.update { it.copy(email = authenticatorRepository.currentUser?.email ?: "") }
        fetchBooks()
    }

    fun onIntent(intent: DashboardIntent) {
        when (intent) {
            DashboardIntent.AddBook -> navigateToAddBook()
            is DashboardIntent.FetchBooks -> fetchBooks(intent.userId)
            DashboardIntent.Logout -> logout()
        }
    }

    private fun fetchBooks(userId: String? = authenticatorRepository.currentUser?.uid) {
        val snapshot = _state.value
        if (snapshot.isLoading) return
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                repo.getAllBooks(userId)?.collect { books ->
                    _state.update { it.copy(booksListing = books) }
                }
            } catch (exception: Exception) {
                _state.update { it.copy(errorMessage = exception.message) }
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun logout() {
        viewModelScope.launch {
            authenticatorRepository.signOut()
            navigator.replaceTo(Screen.Login)
        }
    }

    private fun navigateToAddBook() {
        viewModelScope.launch {
            navigator.navigateTo(Screen.AddBook)
        }
    }
}

//TODO base screen/vm/state