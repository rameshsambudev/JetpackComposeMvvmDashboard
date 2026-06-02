package com.example.mfcompose.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mfcompose.ui.state.SignupUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignupViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, error = null) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, error = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, error = null) }
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword, error = null) }
    }

    fun signup() {
        val state = _uiState.value
        when {
            state.name.isBlank() || state.email.isBlank() || state.password.isBlank() -> {
                _uiState.update { it.copy(error = "Please fill in all fields") }
                return
            }
            state.password != state.confirmPassword -> {
                _uiState.update { it.copy(error = "Passwords do not match") }
                return
            }
            state.password.length < 6 -> {
                _uiState.update { it.copy(error = "Password must be at least 6 characters") }
                return
            }
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            delay(1500) // Simulate network call
            _uiState.update { it.copy(isLoading = false, isSignupSuccess = true) }
        }
    }

    fun resetState() {
        _uiState.update { it.copy(isSignupSuccess = false) }
    }
}
