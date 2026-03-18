package com.example.androidvk_3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidvk_3.R
import com.example.androidvk_3.data.AppData
import com.example.androidvk_3.data.AppUiState
import com.example.androidvk_3.domain.model.App
import com.example.androidvk_3.domain.usecase.GetAppByIdUseCase
import com.example.androidvk_3.domain.usecase.GetAppsUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    private val getAppsUseCase: GetAppsUseCase,
    private val getAppByIdUseCase: GetAppByIdUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState(isLoading = true))
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()
    private val _events = MutableSharedFlow<AppEvent>()
    val events = _events.asSharedFlow()

    private var wasSnackbarShown = false

    init {
        loadApps()
    }
    private fun loadApps() {
        viewModelScope.launch {
            getAppsUseCase()
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = "Ошибка загрузки: ${exception.message}"
                        )
                    }
                    _events.emit(AppEvent.ShowError("Не удалось загрузить приложения"))
                }
                .collectLatest { apps ->
                    _uiState.update {
                        it.copy(
                            apps = apps,
                            isLoading = false,
                            error = null
                        )
                    }
                }
        }
    }
    fun loadAppById(id: Int) {
        viewModelScope.launch {
            val app = getAppByIdUseCase(id)
            _uiState.update {
                it.copy(selectedApp = app)
            }
        }
    }

    fun onAppIconClick(app: App) {
        viewModelScope.launch {
            if (!wasSnackbarShown) {
                wasSnackbarShown = true
                _events.emit(AppEvent.ShowSnackbar("Нажата иконка: ${app.name}"))
                _uiState.update {
                    it.copy(lastAction = "Clicked ${app.name}")
                }
            }
        }
    }

    fun onAppItemClick(app: App) {
        viewModelScope.launch {
            _events.emit(AppEvent.NavigateToDetail(app.id))
        }
    }
    fun resetSnackbarFlag() {
        wasSnackbarShown = false
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

}