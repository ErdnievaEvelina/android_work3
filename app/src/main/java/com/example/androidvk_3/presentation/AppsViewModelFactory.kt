package com.example.androidvk_3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.androidvk_3.domain.usecase.GetAppByIdUseCase
import com.example.androidvk_3.domain.usecase.GetAppsUseCase

class AppsViewModelFactory(
    private val getAppsUseCase: GetAppsUseCase,
    private val getAppByIdUseCase: GetAppByIdUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            return AppViewModel(
                getAppsUseCase = getAppsUseCase,
                getAppByIdUseCase = getAppByIdUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}