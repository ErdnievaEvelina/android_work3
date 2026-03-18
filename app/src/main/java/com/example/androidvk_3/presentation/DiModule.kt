package com.example.androidvk_3.presentation
import com.example.androidvk_3.data.datasource.LocalAppDataSource
import com.example.androidvk_3.data.mapper.AppMapper
import com.example.androidvk_3.data.repository.AppRepositoryImpl
import com.example.androidvk_3.domain.repository.AppRepository
import com.example.androidvk_3.domain.usecase.GetAppByIdUseCase
import com.example.androidvk_3.domain.usecase.GetAppsUseCase
object DiModule {
    private val localDataSource by lazy { LocalAppDataSource() }
    private val appMapper by lazy { AppMapper() }

    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(localDataSource, appMapper)
    }

    val getAppsUseCase: GetAppsUseCase by lazy {
        GetAppsUseCase(appRepository)
    }

    val getAppByIdUseCase: GetAppByIdUseCase by lazy {
        GetAppByIdUseCase(appRepository)
    }
}