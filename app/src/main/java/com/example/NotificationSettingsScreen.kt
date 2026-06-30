package com.example

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationSettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan Notifikasi", style = MaterialTheme.typography.titleLarge) },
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
                Text(
                    text = "Perubahan hanya berlaku untuk notifikasi push. Peringatan yang sudah ada di Pusat Pesan akan tetap ada.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer
                ) {
                    Column {
                        NotificationToggle("Instalasi Aplikasi Baru", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Percobaan Aplikasi Terblokir", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Peringatan Geofence", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Deteksi Konten Sosial", false)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Deteksi Gambar Tidak Pantas", false)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Pemantauan Panggilan & SMS", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Penjelajahan Aman", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Masalah Izin", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Nyalakan/Matikan", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Peringatan Baterai Lemah", true)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        NotificationToggle("Perangkat Offline/Online", true)
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun NotificationToggle(label: String, initialValue: Boolean) {
    var checked by remember { mutableStateOf(initialValue) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = { checked = it })
    }
}
