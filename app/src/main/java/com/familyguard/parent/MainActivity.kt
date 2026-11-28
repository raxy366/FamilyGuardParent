package com.familyguard.parent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                FamilyGuardScreen()
            }
        }
    }
}

@Composable
fun FamilyGuardScreen() {
    var childName by remember { mutableStateOf("Perangkat Anak") }

    val features = listOf(
        "Status perangkat anak",
        "Aktivitas penggunaan aplikasi",
        "Batas waktu penggunaan",
        "Daftar aplikasi terpasang",
        "Kunci perangkat",
        "Berbagi layar dengan persetujuan anak",
        "Kamera dengan izin dan indikator aktif"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("FamilyGuard Parent") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Panel Orang Tua",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            item {
                OutlinedTextField(
                    value = childName,
                    onValueChange = { childName = it },
                    label = { Text("Nama perangkat anak") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Text("Fitur FamilyGuard")
            }

            items(features) { feature ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(feature)
                    }
                }
            }

            item {
                Text(
                    text = "Status: Tampilan awal aplikasi. Hubungkan aplikasi anak untuk mengaktifkan fitur.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
