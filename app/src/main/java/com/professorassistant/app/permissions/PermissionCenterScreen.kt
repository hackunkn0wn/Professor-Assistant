package com.professorassistant.app.permissions

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.professorassistant.app.common.FeatureCard
import com.professorassistant.app.common.ScreenHeading
import com.professorassistant.app.core.feature.registry.FeatureRegistry
import com.professorassistant.app.core.feature.registry.ProfessorFeature

private data class PermissionStatus(
    val name: String,
    val permission: String,
    val minimumApi: Int = Build.VERSION_CODES.M,
)

private val DANGEROUS_PERMISSIONS = setOf(
    Manifest.permission.RECORD_AUDIO,
    Manifest.permission.READ_CONTACTS,
    Manifest.permission.CALL_PHONE,
    Manifest.permission.SEND_SMS,
    Manifest.permission.POST_NOTIFICATIONS,
)

@Composable
fun PermissionCenterScreen(
    onFeatureClick: (ProfessorFeature) -> Unit,
) {
    val context = LocalContext.current
    val requestedPermissions = remember(context) {
        context.packageManager
            .getPackageInfo(context.packageName, PackageManager.GET_PERMISSIONS)
            .requestedPermissions
            ?.toSet()
            .orEmpty()
    }
    val dangerousPermissionsRequested = remember(requestedPermissions) {
        requestedPermissions.any { it in DANGEROUS_PERMISSIONS }
    }
    val statuses = remember(context, requestedPermissions) {
        listOf(
            PermissionStatus("Microphone", Manifest.permission.RECORD_AUDIO),
            PermissionStatus("Contacts", Manifest.permission.READ_CONTACTS),
            PermissionStatus("Phone calls", Manifest.permission.CALL_PHONE),
            PermissionStatus("SMS", Manifest.permission.SEND_SMS),
            PermissionStatus(
                name = "Notifications",
                permission = Manifest.permission.POST_NOTIFICATIONS,
                minimumApi = Build.VERSION_CODES.TIRAMISU,
            ),
        ).map { item ->
            val status = when {
                Build.VERSION.SDK_INT < item.minimumApi -> "Not applicable on this Android version"
                item.permission !in requestedPermissions -> "Not requested"
                ContextCompat.checkSelfPermission(context, item.permission) == PackageManager.PERMISSION_GRANTED -> "Granted"
                else -> "Not granted"
            }
            item.name to status
        }
    }
    val permissionFeature = requireNotNull(FeatureRegistry.find("privacy.permission_center"))

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            ScreenHeading(
                eyebrow = "Your controls · Permissions",
                title = "Access, made visible.",
                description = if (!dangerousPermissionsRequested) {
                    "Professor has not requested dangerous permissions. This screen does not request access."
                } else {
                    "Review the app permissions requested by Professor. This screen does not request access."
                },
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(
                    modifier = Modifier.padding(17.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    statuses.forEach { (name, status) ->
                        PermissionStatusRow(name = name, status = status)
                    }
                }
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = "Accessibility and notification-listener services are not configured in this build.",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
        item {
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null),
                    )
                    context.startActivity(intent)
                },
            ) {
                Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null)
                Text("  Open Android app settings")
            }
        }
        item {
            Text(
                text = "Permission center controls for special access are still in development.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            FeatureCard(
                feature = permissionFeature,
                onClick = { onFeatureClick(permissionFeature) },
            )
        }
    }
}

@Composable
private fun PermissionStatusRow(
    name: String,
    status: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        Text(
            text = status,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
