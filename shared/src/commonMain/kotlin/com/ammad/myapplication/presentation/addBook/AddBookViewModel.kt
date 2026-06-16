package com.ammad.myapplication.presentation.addBook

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

data class AddBookState(
    val title: String = "",
    val author: String = "",
    val year: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface AddBookIntent {
    data object AddBook : AddBookIntent
    data object Cancel : AddBookIntent
    data class TitleChanged(val title: String) : AddBookIntent
    data class AuthorChanged(val author: String) : AddBookIntent
    data class YearChanged(val year: String) : AddBookIntent
}

class AddBookViewModel(
    private val authenticatorRepository: AuthenticatorRepository,
    private val navigator: Navigator,
    private val repo: BookRepository
) : ViewModel() {
    private val _state = MutableStateFlow(AddBookState())
    val state: StateFlow<AddBookState> = _state.asStateFlow()

    fun onIntent(intent: AddBookIntent) {
        when (intent) {
            AddBookIntent.AddBook -> addBook()
            AddBookIntent.Cancel -> {
                viewModelScope.launch {
                    navigator.goBack()
                }
            }
            is AddBookIntent.AuthorChanged -> _state.update { it.copy(author = intent.author) }
            is AddBookIntent.TitleChanged -> _state.update { it.copy(title = intent.title) }
            is AddBookIntent.YearChanged -> _state.update { it.copy(year = intent.year) }
        }
    }

    private fun addBook() {
        val snapshot = _state.value
        if (snapshot.isSubmitting) return
        viewModelScope.launch {
            _state.update { it.copy(isSubmitting = true, errorMessage = null) }
            try {
                val book = Book(
                    title = snapshot.title,
                    author = snapshot.author,
                    year = snapshot.year,
                    userId = authenticatorRepository.currentUser?.uid ?: ""
                )
                repo.insertBook(book)
                navigator.replaceTo(Screen.Dashboard)
            } catch (exception: Exception) {
                _state.update { it.copy(errorMessage = exception.message) }
            } finally {
                _state.update { it.copy(isSubmitting = false) }
            }
        }
    }
}