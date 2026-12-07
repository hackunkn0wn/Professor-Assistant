package com.professorassistant.app.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.professorassistant.app.core.settings.UserSettingsRepository
import com.professorassistant.app.data.settings.DataStoreUserSettingsRepository
import com.professorassistant.app.data.settings.professorSettingsDataStore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SettingsModule {
    @Binds
    @Singleton
    abstract fun bindUserSettingsRepository(
        repository: DataStoreUserSettingsRepository,
    ): UserSettingsRepository

    companion object {
        @Provides
        @Singleton
        fun provideSettingsDataStore(
            @ApplicationContext context: Context,
        ): DataStore<Preferences> = context.professorSettingsDataStore
    }
}
