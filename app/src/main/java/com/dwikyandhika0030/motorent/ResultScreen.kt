package com.dwikyandhika0030.motorent

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    nama: String,
    motor: String,
    hari: String,
    total: String
) {

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hasil Rental") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text("Nama: $nama")
            Text("Motor: $motor")
            Text("Lama Sewa: $hari hari")
            Text("Total Harga: Rp $total")

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 BUTTON SHARE (WAJIB NILAI)
            Button(onClick = {

                val intent = Intent(Intent.ACTION_SEND)
                intent.type = "text/plain"
                intent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Saya menyewa motor $motor selama $hari hari dengan total Rp $total"
                )

                context.startActivity(
                    Intent.createChooser(intent, "Bagikan ke")
                )

            }) {
                Text("Share")
            }
        }
    }
}