package com.shubhamdev.stepcounter.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import com.shubhamdev.stepcounter.data.datastore.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefs: PreferencesManager
) : ViewModel() {

    val uiState = prefs.userPreferencesFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        UserPreferences()
    )

    fun updateUnitKm(isKm: Boolean) = viewModelScope.launch {
        prefs.setUnitKm(isKm)
    }

    fun updateVibration(enabled: Boolean) = viewModelScope.launch {
        prefs.setVibration(enabled)
    }

    fun updateNotifications(enabled: Boolean) = viewModelScope.launch {
        prefs.setNotifications(enabled)
    }
}
