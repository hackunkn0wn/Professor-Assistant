package com.professorassistant.app.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.professorassistant.app.common.FeatureCard
import com.professorassistant.app.common.ScreenHeading
import com.professorassistant.app.core.feature.registry.FeatureRegistry
import com.professorassistant.app.core.feature.registry.ProfessorFeature
import com.professorassistant.app.core.settings.ThemeMode

@Composable
fun SettingsScreen(
    themeMode: ThemeMode,
    errorMessage: String?,
    onThemeModeChange: (ThemeMode) -> Unit,
    onNavigate: (String) -> Unit,
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val personality = requireNotNull(FeatureRegistry.find("core.custom_personality"))
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Personalize · Settings",
                title = "Make it yours.",
                description = "Change the app's appearance and review your privacy controls.",
            )
        }
        item {
            Text(
                text = "APPEARANCE",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
            ) {
                Column(modifier = Modifier.padding(vertical = 6.dp)) {
                    ThemeMode.entries.forEach { option ->
                        ThemePreferenceRow(
                            mode = option,
                            selected = themeMode == option,
                            onClick = { onThemeModeChange(option) },
                        )
                    }
                }
            }
            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    modifier = Modifier.padding(top = 8.dp),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
        item {
            Text(
                text = "YOUR CONTROLS",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
            )
            SettingsDestinationCard(
                icon = Icons.Default.Lock,
                title = "Permission center",
                summary = "See requested permissions and Android settings",
                onClick = { onNavigate("permissions") },
            )
            SettingsDestinationCard(
                icon = Icons.Default.Security,
                title = "Privacy & security",
                summary = "Review current data and service status",
                onClick = { onNavigate("privacy") },
            )
            SettingsDestinationCard(
                icon = Icons.Default.Info,
                title = "About Professor",
                summary = "Project details and current build status",
                onClick = { onNavigate("about") },
            )
            FeatureCard(
                feature = personality,
                onClick = { onFeatureClick(personality) },
                modifier = Modifier.padding(top = 10.dp),
            )
        }
        item {
            Text(
                text = "Theme preference is stored on this device. No account is required.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ThemePreferenceRow(
    mode: ThemeMode,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val title = when (mode) {
        ThemeMode.SYSTEM -> "System default"
        ThemeMode.LIGHT -> "Light"
        ThemeMode.DARK -> "Dark"
    }
    val detail = when (mode) {
        ThemeMode.SYSTEM -> "Follow your device's appearance"
        ThemeMode.LIGHT -> "Use a bright interface"
        ThemeMode.DARK -> "Use the deep navy interface"
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                role = Role.RadioButton,
                onClick = onClick,
            )
            .semantics {
                contentDescription = "$title theme preference"
                this.selected = selected
            }
            .padding(horizontal = 16.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Text(
                detail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SettingsDestinationCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    summary: String,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            androidx.compose.material3.Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            androidx.compose.material3.Icon(
                imageVector = Icons.Default.Tune,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
