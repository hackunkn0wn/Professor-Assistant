package com.professorassistant.app.feature

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.professorassistant.app.common.AssistantOrb
import com.professorassistant.app.common.FeatureCard
import com.professorassistant.app.common.FeatureStatusBadge
import com.professorassistant.app.common.ScreenHeading
import com.professorassistant.app.core.feature.registry.FeatureCategory
import com.professorassistant.app.core.feature.registry.FeatureRegistry
import com.professorassistant.app.core.feature.registry.ProfessorFeature

@Composable
fun VoiceAssistantScreen(
    onFeatureClick: (ProfessorFeature) -> Unit,
    onNavigate: (String) -> Unit,
) {
    val voice = requireNotNull(FeatureRegistry.find("core.voice_assistant"))
    val speech = requireNotNull(FeatureRegistry.find("core.speech_recognition"))
    val speechOutput = requireNotNull(FeatureRegistry.find("core.text_to_speech"))
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item {
            ScreenHeading(
                eyebrow = "Assistant · Voice",
                title = "Speak naturally.",
                description = "Voice input is not enabled in this foundation build.",
            )
        }
        item {
            AssistantOrb(size = 206.dp, onClick = { onFeatureClick(voice) })
        }
        item {
            FeatureStatusBadge(voice)
        }
        item {
            Text(
                text = "No microphone permission has been requested. Tap a capability to see its implementation status.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        item {
            FeatureCard(speech, onClick = { onFeatureClick(speech) })
        }
        item {
            FeatureCard(speechOutput, onClick = { onFeatureClick(speechOutput) })
        }
        item {
            OutlinedButton(onClick = { onNavigate("chat") }) {
                Icon(Icons.Default.ChatBubbleOutline, contentDescription = null)
                Text("  Open text chat")
            }
        }
    }
}

@Composable
fun TextChatScreen(
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val feature = requireNotNull(FeatureRegistry.find("core.text_chat"))
    val contextFeature = requireNotNull(FeatureRegistry.find("core.context_awareness"))
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Assistant · Text",
                title = "A conversation, when you're ready.",
                description = "Text chat and conversation storage are not implemented yet.",
            )
        }
        item {
            EmptyFeaturePanel(
                icon = Icons.Default.ChatBubbleOutline,
                title = "Your conversation starts here",
                message = "There are no messages or generated replies in this build.",
            )
        }
        item {
            FeatureCard(feature, onClick = { onFeatureClick(feature) })
        }
        item {
            FeatureCard(contextFeature, onClick = { onFeatureClick(contextFeature) })
        }
    }
}

@Composable
fun FeatureExplorerScreen(
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf<FeatureCategory?>(null) }
    val visibleFeatures = remember(selectedCategory) {
        selectedCategory?.let(FeatureRegistry::byCategory) ?: FeatureRegistry.all
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Explore · Feature registry",
                title = "Designed for more.",
                description = "Every planned feature is listed here. Status comes from the single feature registry.",
            )
        }
        item {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("All · ${FeatureRegistry.all.size}") },
                )
                FeatureCategory.entries.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category.displayName) },
                    )
                }
            }
        }
        item {
            Text(
                text = "${visibleFeatures.size} features · Tap any row for details",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        items(visibleFeatures, key = { it.id }) { feature ->
            FeatureCard(feature = feature, onClick = { onFeatureClick(feature) })
        }
    }
}

@Composable
fun AutomationScreen(
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val features = FeatureRegistry.byCategory(FeatureCategory.AUTOMATION)
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Tools · Automation",
                title = "Your routines, in time.",
                description = "Automation is not active. No background tasks are scheduled in this build.",
            )
        }
        item {
            EmptyFeaturePanel(
                icon = Icons.Default.Bolt,
                title = "No automations yet",
                message = "Routine creation and task execution are coming soon.",
            )
        }
        items(features, key = { it.id }) { feature ->
            FeatureCard(feature = feature, onClick = { onFeatureClick(feature) })
        }
    }
}

@Composable
fun ConversationHistoryScreen(
    onNavigate: (String) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Your data · History",
                title = "A clear record.",
                description = "Conversation and task history are not implemented in this build.",
            )
        }
        item {
            EmptyFeaturePanel(
                icon = Icons.Default.History,
                title = "Nothing has been recorded",
                message = "Professor has not run tasks or stored conversations.",
            )
        }
        item {
            OutlinedButton(onClick = { onNavigate("features") }) {
                Text("Explore planned features")
            }
        }
    }
}

@Composable
fun PrivacySecurityScreen(
    onNavigate: (String) -> Unit,
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val emergencyFeature = requireNotNull(FeatureRegistry.find("privacy.emergency_disable"))
    val cloudFeature = requireNotNull(FeatureRegistry.find("privacy.cloud_consent"))
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Your data · Privacy",
                title = "Privacy by default.",
                description = "This Phase 0 app has no cloud AI, voice capture, or assistant actions enabled.",
            )
        }
        item {
            PrivacyStatusCard(
                title = "No assistant service running",
                description = "There are no active Professor tasks or background listening services.",
            )
        }
        item {
            PrivacyStatusCard(
                title = "No cloud connection",
                description = "Conversations are not sent to an AI provider in this build.",
            )
        }
        item {
            OutlinedButton(onClick = { onNavigate("permissions") }) {
                Icon(Icons.Default.Lock, contentDescription = null)
                Text("  Open permission center")
            }
        }
        item {
            FeatureCard(cloudFeature, onClick = { onFeatureClick(cloudFeature) })
        }
        item {
            FeatureCard(emergencyFeature, onClick = { onFeatureClick(emergencyFeature) })
        }
    }
}

@Composable
fun AboutProfessorScreen(
    onOpenSource: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Project · About",
                title = "Professor",
                description = "A personal assistant project, built incrementally for Android.",
            )
        }
        item {
            EmptyFeaturePanel(
                icon = Icons.Default.AutoAwesome,
                title = "Built with clarity",
                message = "Kotlin · Jetpack Compose · Material 3 · Minimum Android 8.0",
            )
        }
        item {
            Text(
                text = "This is the Phase 0 foundation. Planned features are visible, but voice, chat responses, Android control, automation, and AI integrations are not available yet.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        item {
            OutlinedButton(onClick = onOpenSource) {
                Text("View source and project updates")
            }
        }
        item {
            Text(
                text = "App version 0.1.0 · Debug build",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun EmptyFeaturePanel(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    message: String,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp),
            )
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun PrivacyStatusCard(
    title: String,
    description: String,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            horizontalArrangement = Arrangement.spacedBy(13.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(
                    description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
