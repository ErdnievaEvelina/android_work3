package com.example.androidvk_3.data

data class AppUiState(
    val apps: List<AppData> = emptyList(),
    val isLoading: Boolean = false,
    val lastAction: String? = null
)
