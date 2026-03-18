package com.example.androidvk_3.domain.usecase

import com.example.androidvk_3.domain.model.App
import com.example.androidvk_3.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow

class GetAppsUseCase(
    private val repository: AppRepository
) {
    operator fun invoke(): Flow<List<App>> = repository.getApps()
}