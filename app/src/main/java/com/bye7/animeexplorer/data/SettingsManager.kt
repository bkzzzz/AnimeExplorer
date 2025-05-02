package com.bye7.animeexplorer.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.bye7.animeexplorer.data.SettingsKeys
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("settings")

data class SettingsState(
    val darkTheme: Boolean = false,
    val fontSize: String = "Medium",
    val fromFile: Boolean = false
)



class SettingsManager(private val context: Context) {
    val settingsFlow: Flow<SettingsState> = context.dataStore.data.map { prefs ->
        SettingsState(
            darkTheme = prefs[SettingsKeys.DARK_MODE] ?: false,
            fontSize  = prefs[SettingsKeys.FONT_SIZE] ?: "Medium",
            fromFile  = prefs[SettingsKeys.FROM_FILE] ?: false
        )
    }

    suspend fun setDarkTheme(on: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[SettingsKeys.DARK_MODE] = on
        }
    }

    suspend fun setFontSize(size: String) {
        context.dataStore.edit { prefs ->
            prefs[SettingsKeys.FONT_SIZE] = size
        }
    }

    suspend fun setFromFile(useFile: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[SettingsKeys.FROM_FILE] = useFile
        }
    }
}
