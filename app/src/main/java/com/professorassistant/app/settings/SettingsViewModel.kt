package com.professorassistant.app.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.professorassistant.app.core.settings.ThemeMode
import com.professorassistant.app.core.settings.UserSettings
import com.professorassistant.app.core.settings.UserSettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

sealed interface SettingsUiState {
    data object Loading : SettingsUiState
    data class Ready(
        val settings: UserSettings,
        val errorMessage: String? = null,
    ) : SettingsUiState
    data class Error(val message: String) : SettingsUiState
}

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: UserSettingsRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<SettingsUiState>(SettingsUiState.Loading)
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()
    private var observeJob: Job? = null

    init {
        observeSettings()
    }

    fun retryLoading() {
        observeSettings()
    }

    fun setThemeMode(themeMode: ThemeMode) {
        viewModelScope.launch {
            try {
                repository.setThemeMode(themeMode)
            } catch (exception: IOException) {
                val current = _uiState.value as? SettingsUiState.Ready ?: return@launch
                _uiState.value = current.copy(errorMessage = "Theme preference could not be saved.")
            }
        }
    }

    fun completeOnboarding(onComplete: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.completeOnboarding()
                onComplete()
            } catch (exception: IOException) {
                val current = _uiState.value as? SettingsUiState.Ready ?: return@launch
                _uiState.value = current.copy(errorMessage = "Onboarding preference could not be saved.")
            }
        }
    }

    private fun observeSettings() {
        observeJob?.cancel()
        _uiState.value = SettingsUiState.Loading
        observeJob = viewModelScope.launch {
            try {
                repository.settings.collect { settings ->
                    _uiState.value = SettingsUiState.Ready(settings)
                }
            } catch (exception: IOException) {
                _uiState.value = SettingsUiState.Error("Professor couldn't load saved settings. Try again.")
            }
        }
    }
}
