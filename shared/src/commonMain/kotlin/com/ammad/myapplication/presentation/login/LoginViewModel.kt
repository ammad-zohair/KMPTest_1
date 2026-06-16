package com.ammad.myapplication.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ammad.myapplication.domain.repository.AuthenticatorRepository
import com.ammad.myapplication.navigation.Navigator
import com.ammad.myapplication.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isSubmitting: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface LoginIntent {
    data class EmailChanged(val value: String) : LoginIntent
    data class PasswordChanged(val value: String) : LoginIntent
    data object Submit : LoginIntent
}

class LoginViewModel(
    private val authenticatorRepository: AuthenticatorRepository,
    private val navigator: Navigator,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.EmailChanged -> _state.update { it.copy(email = intent.value) }
            is LoginIntent.PasswordChanged -> _state.update { it.copy(password = intent.value) }
            LoginIntent.Submit -> submit()
        }
    }

    private fun submit() {
        val snapshot = _state.value
        if (snapshot.isSubmitting) return
        viewModelScope.launch {
            _state.update { it.copy(isSubmitting = true, errorMessage = null) }
            try {
                authenticatorRepository.signUp(snapshot.email, snapshot.password)
                navigator.replaceTo(Screen.Dashboard)
            } catch (_: Exception) {
                try {
                    authenticatorRepository.signIn(snapshot.email, snapshot.password)
                    navigator.replaceTo(Screen.Dashboard)
                } catch (signInException: Exception) {
                    _state.update { it.copy(errorMessage = signInException.message) }
                }
            } finally {
                _state.update { it.copy(isSubmitting = false) }
            }
        }
    }
}
