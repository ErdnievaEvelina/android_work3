package com.example.androidvk_3.data

import com.example.androidvk_3.domain.model.App

data class AppUiState(
    val apps: List<App> = emptyList(),
    val selectedApp: App? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val lastAction: String? = null
)
