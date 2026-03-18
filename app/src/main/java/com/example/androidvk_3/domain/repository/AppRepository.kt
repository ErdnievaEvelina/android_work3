package com.example.androidvk_3.domain.repository

import com.example.androidvk_3.domain.model.App
import kotlinx.coroutines.flow.Flow

interface AppRepository {
    fun getApps(): Flow<List<App>>
    suspend fun getAppById(id: Int): App?
}