package com.professorassistant.app.common

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.professorassistant.app.core.feature.registry.FeatureAvailability
import com.professorassistant.app.core.feature.registry.FeaturePermission
import com.professorassistant.app.core.feature.registry.ProfessorFeature

@Composable
fun AssistantOrb(
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.Dp = 164.dp,
    onClick: (() -> Unit)? = null,
) {
    val transition = rememberInfiniteTransition(label = "assistant-orb")
    val scale by transition.animateFloat(
        initialValue = 0.97f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2_400),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "orb-breathe",
    )
    val orbModifier = modifier
            .size(size)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
    Box(
        modifier = if (onClick == null) {
            orbModifier
        } else {
            orbModifier
                .clickable(onClick = onClick)
                .semantics { contentDescription = "Open voice assistant details" }
        },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(size * 0.78f)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(size * 0.53f)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(size * 0.23f),
                )
            }
        }
    }
}

@Composable
fun FeatureStatusBadge(feature: ProfessorFeature) {
    val (label, color) = when (feature.availability) {
        FeatureAvailability.AVAILABLE -> "AVAILABLE" to MaterialTheme.colorScheme.primary
        FeatureAvailability.BETA -> "BETA" to MaterialTheme.colorScheme.tertiary
        FeatureAvailability.COMING_SOON -> "COMING SOON" to MaterialTheme.colorScheme.onSurfaceVariant
        FeatureAvailability.DISABLED -> "DISABLED" to MaterialTheme.colorScheme.error
    }
    Surface(
        color = color.copy(alpha = 0.12f),
        shape = RoundedCornerShape(50),
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
            color = color,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun FeatureCard(
    feature: ProfessorFeature,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shape = RoundedCornerShape(18.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Text(
                    text = feature.displayName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = feature.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.width(10.dp))
            FeatureStatusBadge(feature)
        }
    }
}

@Composable
fun FeatureInfoDialog(
    feature: ProfessorFeature,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(feature.displayName)
                FeatureStatusBadge(feature)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(feature.description)
                if (feature.requiredPermissions.isNotEmpty()) {
                    Text(
                        text = "Permission needed when implemented: ${
                            feature.requiredPermissions.joinToString { it.displayLabel() }
                        }",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (!feature.isUsable) {
                    Text(
                        text = "This feature is not active in this build. No action will be run.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Got it")
            }
        },
    )
}

@Composable
fun ScreenHeading(
    eyebrow: String,
    title: String,
    description: String,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = eyebrow.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private fun FeaturePermission.displayLabel(): String = when (this) {
    FeaturePermission.MICROPHONE -> "Microphone"
    FeaturePermission.ACCESSIBILITY -> "Accessibility"
    FeaturePermission.NOTIFICATIONS -> "Notification access"
    FeaturePermission.CONTACTS -> "Contacts"
    FeaturePermission.PHONE -> "Phone"
    FeaturePermission.SMS -> "SMS"
    FeaturePermission.SCREEN_CAPTURE -> "Screen capture"
    FeaturePermission.MODIFY_SYSTEM_SETTINGS -> "Modify system settings"
    FeaturePermission.BLUETOOTH -> "Bluetooth"
    FeaturePermission.FOREGROUND_SERVICE -> "Foreground service"
    FeaturePermission.CALENDAR -> "Calendar"
    FeaturePermission.ALARM -> "Alarms"
    FeaturePermission.POST_NOTIFICATIONS -> "Notifications"
    FeaturePermission.INTERNET -> "Internet"
}
