package com.example

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(32.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().clickable { navController.navigate("generic_detail/Profile Details") }
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.size(80.dp)
                    ) {
                        Icon(Icons.Outlined.Person, contentDescription = null, modifier = Modifier.padding(16.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("pacar anis", style = MaterialTheme.typography.titleLarge)
                        Text("akundiscord4730@gmail.com", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    IconButton(onClick = { navController.navigate("generic_detail/Profile Details") }) {
                        Icon(Icons.Filled.ChevronRight, contentDescription = null)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer
                ) {
                    Column {
                        ProfileSettingsItem("My Subscription", "Your subscription has expired", Icons.Outlined.AddBox, value = "Subscription Plan", hasError = true) { navController.navigate("generic_detail/My Subscription") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Family Members", icon = Icons.Outlined.Group, isPro = true) { navController.navigate("generic_detail/Family Members") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Email Subscription", icon = Icons.Outlined.Email, isPro = true) { navController.navigate("generic_detail/Email Subscription") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Child Devices", icon = Icons.Outlined.Devices, value = "1") { navController.navigate("generic_detail/Child Devices") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Admin Code", icon = Icons.Outlined.Lock) { navController.navigate("generic_detail/Admin Code") }
                    }
                }
            }
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer
                ) {
                    Column {
                        ProfileSettingsItem("Clear Cache", icon = Icons.Outlined.CleaningServices) { navController.navigate("generic_detail/Clear Cache") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Invite Friends", icon = Icons.Outlined.Email) { navController.navigate("generic_detail/Invite Friends") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("Rate Us", icon = Icons.Outlined.StarRate) { navController.navigate("generic_detail/Rate Us") }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileSettingsItem("About Us", icon = Icons.Outlined.Info, value = "Version 2.7") { navController.navigate("generic_detail/About Us") }
                    }
                }
            }
            item {
                Button(
                    onClick = { navController.navigate("login") { popUpTo(0) } },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Text("Logout", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ProfileSettingsItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector,
    value: String? = null,
    isPro: Boolean = false,
    hasError: Boolean = false,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            if (subtitle != null) {
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = if (hasError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (value != null) {
            Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.width(8.dp))
        }
        if (isPro) {
            Text("PRO", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        } else {
            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
