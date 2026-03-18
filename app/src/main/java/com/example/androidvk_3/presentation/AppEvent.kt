package com.example.androidvk_3.presentation

sealed class AppEvent {
    data class ShowSnackbar(val message: String) : AppEvent()
    data class NavigateToDetail(val appId: Int) : AppEvent()
    data class ShowError(val message: String) : AppEvent()
}