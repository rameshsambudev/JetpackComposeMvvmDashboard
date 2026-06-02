package com.example.mfcompose.ui.state

data class KycUiState(
    val documentType: String = "",
    val documentNumber: String = "",
    val isUploaded: Boolean = false,
    val isLoading: Boolean = false,
    val isVerified: Boolean = false,
    val error: String? = null
)
