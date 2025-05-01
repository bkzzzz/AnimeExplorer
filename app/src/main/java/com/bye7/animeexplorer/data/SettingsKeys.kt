package com.bye7.animeexplorer.data

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object SettingsKeys {
    val DARK_MODE  = booleanPreferencesKey("dark_mode")
    val FONT_SIZE  = stringPreferencesKey("font_size")
    val FROM_FILE  = booleanPreferencesKey("from_file")
}