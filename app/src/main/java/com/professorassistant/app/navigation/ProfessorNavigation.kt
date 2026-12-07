package com.professorassistant.app.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.professorassistant.app.common.FeatureInfoDialog
import com.professorassistant.app.core.feature.registry.ProfessorFeature
import com.professorassistant.app.core.settings.UserSettings
import com.professorassistant.app.dashboard.DashboardScreen
import com.professorassistant.app.designsystem.theme.ProfessorTheme
import com.professorassistant.app.feature.AboutProfessorScreen
import com.professorassistant.app.feature.AutomationScreen
import com.professorassistant.app.feature.ConversationHistoryScreen
import com.professorassistant.app.feature.FeatureExplorerScreen
import com.professorassistant.app.feature.PrivacySecurityScreen
import com.professorassistant.app.feature.TextChatScreen
import com.professorassistant.app.feature.VoiceAssistantScreen
import com.professorassistant.app.onboarding.OnboardingScreen
import com.professorassistant.app.permissions.PermissionCenterScreen
import com.professorassistant.app.settings.SettingsScreen
import com.professorassistant.app.settings.SettingsUiState
import com.professorassistant.app.settings.SettingsViewModel

object ProfessorRoute {
    const val ONBOARDING = "onboarding"
    const val DASHBOARD = "dashboard"
    const val ASSISTANT = "assistant"
    const val CHAT = "chat"
    const val FEATURES = "features"
    const val AUTOMATION = "automation"
    const val HISTORY = "history"
    const val PERMISSIONS = "permissions"
    const val PRIVACY = "privacy"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
}

private data class BottomDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

private val bottomDestinations = listOf(
    BottomDestination(ProfessorRoute.DASHBOARD, "Home", Icons.Default.Home),
    BottomDestination(ProfessorRoute.ASSISTANT, "Assistant", Icons.Default.Mic),
    BottomDestination(ProfessorRoute.FEATURES, "Explore", Icons.Default.Explore),
    BottomDestination(ProfessorRoute.SETTINGS, "Settings", Icons.Default.Settings),
)

@Composable
fun ProfessorNavigationRoot(
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        SettingsUiState.Loading -> ProfessorTheme {
            ProfessorSplashScreen()
        }
        is SettingsUiState.Error -> ProfessorTheme {
            SettingsLoadErrorScreen(
                message = state.message,
                onRetry = viewModel::retryLoading,
            )
        }
        is SettingsUiState.Ready -> ProfessorTheme(themeMode = state.settings.themeMode) {
            ProfessorNavigation(
                settings = state.settings,
                settingsError = state.errorMessage,
                viewModel = viewModel,
            )
        }
    }
}

@Composable
private fun ProfessorNavigation(
    settings: UserSettings,
    settingsError: String?,
    viewModel: SettingsViewModel,
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val backStackEntry by navController.currentBackStackEntryAsState()
    val initialRoute = remember {
        if (settings.onboardingCompleted) ProfessorRoute.DASHBOARD else ProfessorRoute.ONBOARDING
    }
    val currentRoute = backStackEntry?.destination?.route ?: initialRoute
    var selectedFeature by remember { mutableStateOf<ProfessorFeature?>(null) }
    val onboardingOnly = currentRoute == ProfessorRoute.ONBOARDING

    Scaffold(
        topBar = {
            if (!onboardingOnly) {
                ProfessorTopBar(
                    title = currentRoute.screenTitle(),
                    onSettings = { navController.navigateTo(ProfessorRoute.SETTINGS) },
                    onAbout = { navController.navigateTo(ProfessorRoute.ABOUT) },
                )
            }
        },
        bottomBar = {
            if (!onboardingOnly) {
                ProfessorBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route -> navController.navigateTo(route) },
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = initialRoute,
            modifier = Modifier.padding(padding),
        ) {
            composable(ProfessorRoute.ONBOARDING) {
                OnboardingScreen(
                    errorMessage = settingsError,
                    onContinue = {
                        viewModel.completeOnboarding {
                            navController.navigate(ProfessorRoute.DASHBOARD) {
                                popUpTo(ProfessorRoute.ONBOARDING) { inclusive = true }
                            }
                        }
                    },
                )
            }
            composable(ProfessorRoute.DASHBOARD) {
                DashboardScreen(
                    onNavigate = { route -> navController.navigateTo(route) },
                    onFeatureClick = { selectedFeature = it },
                )
            }
            composable(ProfessorRoute.ASSISTANT) {
                VoiceAssistantScreen(
                    onFeatureClick = { selectedFeature = it },
                    onNavigate = { route -> navController.navigateTo(route) },
                )
            }
            composable(ProfessorRoute.CHAT) {
                TextChatScreen(onFeatureClick = { selectedFeature = it })
            }
            composable(ProfessorRoute.FEATURES) {
                FeatureExplorerScreen(onFeatureClick = { selectedFeature = it })
            }
            composable(ProfessorRoute.AUTOMATION) {
                AutomationScreen(onFeatureClick = { selectedFeature = it })
            }
            composable(ProfessorRoute.HISTORY) {
                ConversationHistoryScreen(onNavigate = { route -> navController.navigateTo(route) })
            }
            composable(ProfessorRoute.PERMISSIONS) {
                PermissionCenterScreen(
                    onFeatureClick = { selectedFeature = it },
                )
            }
            composable(ProfessorRoute.PRIVACY) {
                PrivacySecurityScreen(
                    onNavigate = { route -> navController.navigateTo(route) },
                    onFeatureClick = { selectedFeature = it },
                )
            }
            composable(ProfessorRoute.SETTINGS) {
                SettingsScreen(
                    themeMode = settings.themeMode,
                    errorMessage = settingsError,
                    onThemeModeChange = viewModel::setThemeMode,
                    onNavigate = { route -> navController.navigateTo(route) },
                    onFeatureClick = { selectedFeature = it },
                )
            }
            composable(ProfessorRoute.ABOUT) {
                AboutProfessorScreen(
                    onOpenSource = {
                        context.startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://github.com/hackunkn0wn/Professor-Assistant"),
                            ),
                        )
                    },
                )
            }
        }
    }

    selectedFeature?.let { feature ->
        FeatureInfoDialog(
            feature = feature,
            onDismiss = { selectedFeature = null },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProfessorTopBar(
    title: String,
    onSettings: () -> Unit,
    onAbout: () -> Unit,
) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                Surface(
                    modifier = Modifier.size(36.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = androidx.compose.foundation.shape.CircleShape,
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(9.dp),
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(
                        text = "PROFESSOR",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                }
            }
        },
        actions = {
            IconButton(onClick = onAbout) {
                Icon(Icons.Default.Info, contentDescription = "About Professor")
            }
            IconButton(onClick = onSettings) {
                Icon(Icons.Default.Settings, contentDescription = "Open settings")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
        ),
    )
}

@Composable
private fun ProfessorBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
) {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        bottomDestinations.forEach { destination ->
            val selected = currentRoute == destination.route ||
                (destination.route == ProfessorRoute.DASHBOARD &&
                    currentRoute in setOf(
                        ProfessorRoute.CHAT,
                        ProfessorRoute.AUTOMATION,
                        ProfessorRoute.HISTORY,
                        ProfessorRoute.PERMISSIONS,
                        ProfessorRoute.PRIVACY,
                        ProfessorRoute.ABOUT,
                    ))
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(destination.route) },
                icon = { Icon(destination.icon, contentDescription = null) },
                label = { Text(destination.label) },
            )
        }
    }
}

@Composable
private fun ProfessorSplashScreen() {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                modifier = Modifier.size(72.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = androidx.compose.foundation.shape.CircleShape,
            ) {
                Icon(
                    Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(20.dp),
                )
            }
            Text(
                text = "PROFESSOR",
                modifier = Modifier.padding(top = 18.dp),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Preparing your private workspace",
                modifier = Modifier.padding(top = 5.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SettingsLoadErrorScreen(
    message: String,
    onRetry: () -> Unit,
) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(message, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            TextButton(
                modifier = Modifier.padding(top = 12.dp),
                onClick = onRetry,
            ) {
                Text("Try again")
            }
        }
    }
}

private fun androidx.navigation.NavHostController.navigateTo(route: String) {
    navigate(route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(ProfessorRoute.DASHBOARD) {
            saveState = true
        }
    }
}

private fun String.screenTitle(): String = when (this) {
    ProfessorRoute.DASHBOARD -> "Your dashboard"
    ProfessorRoute.ASSISTANT -> "Voice assistant"
    ProfessorRoute.CHAT -> "Text chat"
    ProfessorRoute.FEATURES -> "Feature explorer"
    ProfessorRoute.AUTOMATION -> "Automation"
    ProfessorRoute.HISTORY -> "History"
    ProfessorRoute.PERMISSIONS -> "Permission center"
    ProfessorRoute.PRIVACY -> "Privacy & security"
    ProfessorRoute.SETTINGS -> "Settings"
    ProfessorRoute.ABOUT -> "About Professor"
    else -> "Your dashboard"
}
