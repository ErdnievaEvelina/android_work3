package com.example.androidvk_3.domain.usecase

import com.example.androidvk_3.domain.model.App
import com.example.androidvk_3.domain.repository.AppRepository

class GetAppByIdUseCase(
    private val repository: AppRepository
) {
    suspend operator fun invoke(id: Int): App? = repository.getAppById(id)
}