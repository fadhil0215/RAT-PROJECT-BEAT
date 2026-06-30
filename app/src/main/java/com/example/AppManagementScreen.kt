package com.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.VideogameAsset
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppManagementScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Management", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Filled.ArrowBackIosNew, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Manage access and usage limits for installed applications.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search apps...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                var selectedFilter by remember { mutableStateOf("All Apps") }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(selected = selectedFilter == "All Apps", onClick = { selectedFilter = "All Apps" }, label = { Text("All Apps") })
                    FilterChip(selected = selectedFilter == "Blocked", onClick = { selectedFilter = "Blocked" }, label = { Text("Blocked") })
                    FilterChip(selected = selectedFilter == "Allowed", onClick = { selectedFilter = "Allowed" }, label = { Text("Allowed") })
                    FilterChip(selected = selectedFilter == "Time Limits", onClick = { selectedFilter = "Time Limits" }, label = { Text("Time Limits") })
                }
            }
            
            item {
                AppManagementCard(
                    title = "VideoTok",
                    category = "Social",
                    icon = Icons.Outlined.PlayCircle,
                    iconColor = MaterialTheme.colorScheme.secondary,
                    limit = "1h 30m",
                    isBlocked = false
                )
            }
            item {
                AppManagementCard(
                    title = "BlockCraft",
                    category = "Gaming",
                    icon = Icons.Outlined.VideogameAsset,
                    iconColor = MaterialTheme.colorScheme.error,
                    limit = "Blocked",
                    isBlocked = true
                )
            }
            item {
                AppManagementCard(
                    title = "MathQuest",
                    category = "Education",
                    icon = Icons.Outlined.School,
                    iconColor = MaterialTheme.colorScheme.tertiary,
                    limit = null,
                    isBlocked = false
                )
            }
        }
    }
}

@Composable
fun AppManagementCard(
    title: String,
    category: String,
    icon: ImageVector,
    iconColor: Color,
    limit: String?,
    isBlocked: Boolean
) {
    var isEnabled by remember { mutableStateOf(!isBlocked) }
    
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = if (isEnabled) 1f else 0.5f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = iconColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.padding(12.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = iconColor.copy(alpha = 0.1f)
                    ) {
                        Text(category, style = MaterialTheme.typography.labelSmall, color = iconColor, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                    }
                }
                Switch(
                    checked = isEnabled,
                    onCheckedChange = { isEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MaterialTheme.colorScheme.surface,
                        checkedTrackColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
            if (limit != null) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Text("Daily Limit", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(limit, style = MaterialTheme.typography.bodyMedium)
                    }
                    if (isEnabled) {
                        OutlinedButton(onClick = { }) {
                            Icon(Icons.Outlined.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Edit Limit")
                        }
                    } else {
                        OutlinedButton(onClick = { }, enabled = false) {
                            Icon(Icons.Outlined.Block, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Restricted")
                        }
                    }
                }
            }
        }
    }
}
