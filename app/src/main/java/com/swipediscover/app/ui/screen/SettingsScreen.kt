package com.swipediscover.app.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swipediscover.app.ui.theme.Indigo
import com.swipediscover.app.ui.theme.Orange
import com.swipediscover.app.ui.theme.Slate
import com.swipediscover.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: AppViewModel,
    onBack: () -> Unit
) {
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val notificationsEnabled by viewModel.notificationsEnabled.collectAsState()
    val marketingEnabled by viewModel.marketingEnabled.collectAsState()
    val locationEnabled by viewModel.locationEnabled.collectAsState()
    val analyticsEnabled by viewModel.analyticsEnabled.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Settings",
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
                titleContentColor = MaterialTheme.colorScheme.onBackground,
                navigationIconContentColor = MaterialTheme.colorScheme.onBackground
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Appearance section
            SectionHeader(title = "Appearance")

            SettingsSwitchCard {
                ToggleRow(
                    icon = Icons.Filled.DarkMode,
                    iconTint = Color(0xFF6366F1),
                    title = "Dark Theme",
                    subtitle = "Switch between light and dark mode",
                    checked = isDarkTheme,
                    onCheckedChange = { viewModel.setDarkTheme(it) }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Notifications section
            SectionHeader(title = "Notifications")

            SettingsSwitchCard {
                ToggleRow(
                    icon = Icons.Filled.Notifications,
                    iconTint = Orange,
                    title = "Push Notifications",
                    subtitle = "Get alerts for new venues and events",
                    checked = notificationsEnabled,
                    onCheckedChange = { viewModel.setNotificationsEnabled(it) }
                )
                Divider(
                    modifier = Modifier.padding(start = 56.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                ToggleRow(
                    icon = Icons.Filled.NotificationsActive,
                    iconTint = Color(0xFFFBBF24),
                    title = "Marketing Emails",
                    subtitle = "Receive offers and updates from Fringe venues",
                    checked = marketingEnabled,
                    onCheckedChange = { viewModel.setMarketingEnabled(it) }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Privacy section
            SectionHeader(title = "Privacy")

            SettingsSwitchCard {
                ToggleRow(
                    icon = Icons.Filled.LocationOn,
                    iconTint = Color(0xFF10B981),
                    title = "Location Services",
                    subtitle = "Allow app to use your location for nearby venues",
                    checked = locationEnabled,
                    onCheckedChange = { viewModel.setLocationEnabled(it) }
                )
                Divider(
                    modifier = Modifier.padding(start = 56.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                ToggleRow(
                    icon = Icons.Filled.Analytics,
                    iconTint = Slate,
                    title = "Analytics",
                    subtitle = "Help improve the app by sharing usage data",
                    checked = analyticsEnabled,
                    onCheckedChange = { viewModel.setAnalyticsEnabled(it) }
                )
                Divider(
                    modifier = Modifier.padding(start = 56.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                ToggleRow(
                    icon = Icons.Filled.PrivacyTip,
                    iconTint = Color(0xFF8B5CF6),
                    title = "Data Privacy Mode",
                    subtitle = "Limit data collection to essential functions only",
                    checked = !analyticsEnabled && !marketingEnabled,
                    onCheckedChange = { enabled ->
                        if (enabled) {
                            viewModel.setAnalyticsEnabled(false)
                            viewModel.setMarketingEnabled(false)
                        } else {
                            viewModel.setAnalyticsEnabled(true)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // About section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "About",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Slate
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow(label = "Version", value = "1.0.0-beta")
                    InfoRow(label = "Build", value = "Edinburgh Fringe 2026")
                    InfoRow(label = "Platform", value = "Android")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = Slate,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp)
    )
}

@Composable
private fun SettingsSwitchCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            content()
        }
    }
}

@Composable
private fun ToggleRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        androidx.compose.foundation.layout.Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(36.dp)
                .background(
                    color = iconTint.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(10.dp)
                )
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Slate,
                lineHeight = 16.sp
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Indigo,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Slate.copy(alpha = 0.4f)
            )
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = Slate,
            fontWeight = FontWeight.Medium
        )
    }
}
