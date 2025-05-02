package com.bye7.animeexplorer.ui.theme.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bye7.animeexplorer.data.SettingsManager
import com.bye7.animeexplorer.data.SettingsState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(context: Context) : ViewModel() {
    private val mgr = SettingsManager(context)

    val uiState: StateFlow<SettingsState> = mgr.settingsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, SettingsState())

    fun setDarkTheme(on: Boolean) = viewModelScope.launch {
        mgr.setDarkTheme(on)
    }

    fun setFontSize(size: String) = viewModelScope.launch {
        mgr.setFontSize(size)
    }

    fun setFromFile(on: Boolean) = viewModelScope.launch {
        mgr.setFromFile(on)
    }
}