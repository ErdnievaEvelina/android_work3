package com.example.androidvk_3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidvk_3.data.AppData
import com.example.androidvk_3.data.AppUiState
import com.example.androidvk_3.presentation.AppEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel: ViewModel() {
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
            delay(500)

            val apps = listOf(
                AppData(1, "СберБанк Онлайн – с Салютом", "Больше чем банк", "Финансы", R.drawable.ic_sber),
                AppData(2, "Яндекс.Браузер — с Алисой", "Быстрый и безопасный браузер", "Инструменты", R.drawable.ic_browers),
                AppData(3, "Почта Mail.ru", "Почтовый клиент для любых ящиков", "Инструменты", R.drawable.ic_mail),
                AppData(4, "Яндекс Навигатор", "Парковки и заправки – по пути", "Транспорт", R.drawable.ic_navigator),
                AppData(5, "Мой МТС", "Мой МТС — центр экосистемы МТС", "Инструменты", R.drawable.ic_mtc),
                AppData(6, "Яндекс — с Алисой", "Яндекс — поиск всегда под рукой", "Инструменты", R.drawable.ic_alice)
            )
            _uiState.update {
                it.copy(
                    apps = apps,
                    isLoading = false
                )
            }
        }
    }
    fun onAppIconClick(app: AppData) {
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

    fun onAppItemClick(app: AppData) {
        viewModelScope.launch {
            _events.emit(AppEvent.NavigateToDetail(app.id))
        }
    }

}