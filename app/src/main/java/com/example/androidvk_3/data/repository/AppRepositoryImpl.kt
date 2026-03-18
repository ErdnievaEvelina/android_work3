package com.example.androidvk_3.data.repository

import com.example.androidvk_3.data.datasource.LocalAppDataSource
import com.example.androidvk_3.data.mapper.AppMapper
import com.example.androidvk_3.domain.model.App
import com.example.androidvk_3.domain.repository.AppRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AppRepositoryImpl(
    private val localDataSource: LocalAppDataSource,
    private val mapper: AppMapper
) : AppRepository {

    override fun getApps(): Flow<List<App>> = flow {
        delay(500)
        val dtos = localDataSource.getApps()
        val domains = mapper.mapToDomainList(dtos)
        emit(domains)
    }

    override suspend fun getAppById(id: Int): App? {
        val dto = localDataSource.getApps().find { it.id == id }
        return dto?.let { mapper.mapToDomain(it) }
    }
}