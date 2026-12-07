package com.professorassistant.app.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

val Context.professorSettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "professor_settings",
)
