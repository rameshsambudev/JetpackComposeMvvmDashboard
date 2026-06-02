package com.example.mfcompose.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mfcompose.ui.state.KycUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class KycViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(KycUiState())
    val uiState: StateFlow<KycUiState> = _uiState.asStateFlow()

    val documentTypes = listOf("Passport", "Driver's License", "National ID", "Voter ID")

    fun onDocumentTypeChange(type: String) {
        _uiState.update { it.copy(documentType = type, error = null) }
    }

    fun onDocumentNumberChange(number: String) {
        _uiState.update { it.copy(documentNumber = number, error = null) }
    }

    fun uploadDocument() {
        val state = _uiState.value
        if (state.documentType.isBlank() || state.documentNumber.isBlank()) {
            _uiState.update { it.copy(error = "Please select document type and enter number") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            delay(2000) // Simulate upload
            _uiState.update { it.copy(isLoading = false, isUploaded = true) }
        }
    }

    fun verifyDocument() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            delay(2000) // Simulate verification
            _uiState.update { it.copy(isLoading = false, isVerified = true) }
        }
    }

    fun resetState() {
        _uiState.update { it.copy(isVerified = false) }
    }
}
