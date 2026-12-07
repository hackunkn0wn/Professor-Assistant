package com.professorassistant.app.data.settings

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.professorassistant.app.core.settings.ThemeMode
import com.professorassistant.app.core.settings.UserSettings
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DataStoreUserSettingsRepositoryTest {
    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun themeAndOnboardingPreferencesSurviveRepositoryRecreation() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        try {
            val settingsFile = File(temporaryFolder.root, "professor-settings.preferences_pb")
            val dataStore = PreferenceDataStoreFactory.create(
                scope = scope,
                produceFile = { settingsFile },
            )
            val firstRepository = DataStoreUserSettingsRepository(dataStore)

            assertEquals(UserSettings(), firstRepository.settings.first())
            firstRepository.setThemeMode(ThemeMode.DARK)
            firstRepository.completeOnboarding()

            val recreatedRepository = DataStoreUserSettingsRepository(dataStore)
            assertEquals(
                UserSettings(themeMode = ThemeMode.DARK, onboardingCompleted = true),
                recreatedRepository.settings.first(),
            )
        } finally {
            scope.cancel()
        }
    }
}
