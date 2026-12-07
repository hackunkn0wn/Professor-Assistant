package com.professorassistant.app.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.professorassistant.app.common.AssistantOrb
import com.professorassistant.app.common.FeatureCard
import com.professorassistant.app.common.FeatureStatusBadge
import com.professorassistant.app.common.ScreenHeading
import com.professorassistant.app.core.feature.registry.FeatureRegistry
import com.professorassistant.app.core.feature.registry.ProfessorFeature

@Composable
fun DashboardScreen(
    onNavigate: (String) -> Unit,
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val voiceFeature = requireNotNull(FeatureRegistry.find("core.voice_assistant"))
    val chatFeature = requireNotNull(FeatureRegistry.find("core.text_chat"))
    val automationFeature = requireNotNull(FeatureRegistry.find("automation.routines"))
    val memoryFeature = requireNotNull(FeatureRegistry.find("core.personal_memory"))

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Personal assistant · Phase 0",
                title = "Good to see you.",
                description = "Your private workspace is ready. Professor is not listening or running actions.",
            )
        }
        item {
            AssistantOverview(
                feature = voiceFeature,
                onClick = { onFeatureClick(voiceFeature) },
            )
        }
        item {
            Text(
                text = "Quick access",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(10.dp))
            QuickAccessGrid(
                onChat = { onNavigate("chat") },
                onHistory = { onNavigate("history") },
                onAutomation = { onNavigate("automation") },
                onPrivacy = { onNavigate("privacy") },
                chatFeature = chatFeature,
                automationFeature = automationFeature,
            )
        }
        item {
            SectionRow(title = "Assistant capabilities", action = "Explore all") {
                onNavigate("features")
            }
        }
        item {
            FeatureCard(feature = chatFeature, onClick = { onFeatureClick(chatFeature) })
        }
        item {
            FeatureCard(feature = memoryFeature, onClick = { onFeatureClick(memoryFeature) })
        }
        item {
            SectionRow(title = "Recent activity", action = "View history") {
                onNavigate("history")
            }
        }
        item {
            EmptyActivityCard()
        }
        item {
            SectionRow(title = "Privacy & access", action = "Review") {
                onNavigate("permissions")
            }
        }
        item {
            PermissionSummaryCard(onClick = { onNavigate("permissions") })
        }
    }
}

@Composable
private fun AssistantOverview(
    feature: ProfessorFeature,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "PROFESSOR",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                )
                FeatureStatusBadge(feature)
            }
            AssistantOrb(size = 148.dp, onClick = onClick)
            Text(
                text = "Standing by",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Voice interaction is not active in this build.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                onClick = onClick,
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = CircleShape,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = "  See what Professor is learning to do",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickAccessGrid(
    onChat: () -> Unit,
    onHistory: () -> Unit,
    onAutomation: () -> Unit,
    onPrivacy: () -> Unit,
    chatFeature: ProfessorFeature,
    automationFeature: ProfessorFeature,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAccessCard(
                modifier = Modifier.weight(1f),
                title = "Text chat",
                icon = Icons.Default.ChatBubbleOutline,
                feature = chatFeature,
                onClick = onChat,
            )
            QuickAccessCard(
                modifier = Modifier.weight(1f),
                title = "Activity",
                subtitle = "No activity yet",
                icon = Icons.Default.History,
                onClick = onHistory,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAccessCard(
                modifier = Modifier.weight(1f),
                title = "Automation",
                icon = Icons.Default.Bolt,
                feature = automationFeature,
                onClick = onAutomation,
            )
            QuickAccessCard(
                modifier = Modifier.weight(1f),
                title = "Privacy",
                subtitle = "Your controls",
                icon = Icons.Default.Security,
                onClick = onPrivacy,
            )
        }
    }
}

@Composable
private fun QuickAccessCard(
    modifier: Modifier,
    title: String,
    subtitle: String? = null,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    feature: ProfessorFeature? = null,
    onClick: () -> Unit,
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
            )
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            if (feature != null) {
                FeatureStatusBadge(feature)
            } else {
                subtitle?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionRow(
    title: String,
    action: String,
    onAction: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        androidx.compose.material3.TextButton(onClick = onAction) {
            Text(action)
        }
    }
}

@Composable
private fun EmptyActivityCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text("Nothing here yet", fontWeight = FontWeight.SemiBold)
            Text(
                "Professor has not run any tasks in this build.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun PermissionSummaryCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(17.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("Permission overview", fontWeight = FontWeight.SemiBold)
                Text(
                    "Review the permission overview",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}
