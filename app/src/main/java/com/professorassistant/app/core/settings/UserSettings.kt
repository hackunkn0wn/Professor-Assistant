package com.professorassistant.app.core.settings

data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val onboardingCompleted: Boolean = false,
)
