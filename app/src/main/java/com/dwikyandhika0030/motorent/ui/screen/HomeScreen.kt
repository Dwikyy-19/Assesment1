package com.dwikyandhika0030.motorent.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.dwikyandhika0030.motorent.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    var nama by remember { mutableStateOf("") }
    var hari by remember { mutableStateOf("") }
    var motor by remember { mutableStateOf("Scooter") }
    var showError by remember { mutableStateOf(false) }

    val motoRentBlue = Color(0xFF5C6BC0)
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MotoRent", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = motoRentBlue
                ),
                actions = {
                    IconButton(onClick = { navController.navigate("about") }) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "About",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                // Fitur scroll aktif di sini
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {

            // 🖼️ GAMBAR
            Image(
                painter = painterResource(id = R.drawable.motor),
                contentDescription = "Motor",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp) // Sedikit ditinggikan agar konten lebih panjang
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Rental Motor",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = motoRentBlue
            )

            // 💰 DAFTAR HARGA
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EAF6)),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Tarif Sewa Per Hari:",
                        style = MaterialTheme.typography.labelLarge,
                        color = motoRentBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("🛵 Scooter", fontSize = 15.sp)
                        Text("Rp 50.000", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("🏍️ Sport", fontSize = 15.sp)
                        Text("Rp 100.000", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // INPUT NAMA
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama Penyewa") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // INPUT HARI
            OutlinedTextField(
                value = hari,
                onValueChange = { hari = it },
                label = { Text("Lama Sewa (hari)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Pilih Tipe Motor", fontWeight = FontWeight.Bold)

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = motor == "Scooter",
                    onClick = { motor = "Scooter" }
                )
                Text("Scooter")

                Spacer(modifier = Modifier.width(24.dp))

                RadioButton(
                    selected = motor == "Sport",
                    onClick = { motor = "Sport" }
                )
                Text("Sport")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🔵 BUTTON HITUNG
            Button(
                onClick = {
                    val hariInt = hari.toIntOrNull()
                    if (nama.isEmpty() || hariInt == null) {
                        showError = true
                    } else {
                        val harga = if (motor == "Scooter") 50000 else 100000
                        val total = hariInt * harga
                        navController.navigate("result/$nama/$motor/$hariInt/$total")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = motoRentBlue)
            ) {
                Text("Hitung Sekarang", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            // 🔥 TRICK SCROLL:
            // Kita tambahkan Spacer besar di bawah hanya supaya kamu bisa ngetes scroll-nya jalan atau tidak.
            // Jika nanti kontenmu sudah banyak, Spacer ini bisa dihapus atau dikecilkan.
            Spacer(modifier = Modifier.height(100.dp))

            if (showError) {
                AlertDialog(
                    onDismissRequest = { showError = false },
                    confirmButton = {
                        TextButton(onClick = { showError = false }) {
                            Text("OK")
                        }
                    },
                    title = { Text("Data Belum Lengkap") },
                    text = { Text("Pastikan Nama sudah diisi dan Lama Sewa menggunakan angka.") }
                )
            }
        }
    }
}