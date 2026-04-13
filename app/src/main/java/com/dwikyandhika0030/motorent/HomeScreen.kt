package com.dwikyandhika0030.motorent

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class) // ✅ FIX ERROR EXPERIMENTAL
@Composable
fun HomeScreen(navController: NavController) {

    var nama by remember { mutableStateOf("") }
    var hari by remember { mutableStateOf("") }
    var motor by remember { mutableStateOf("Scooter") }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MotoRent") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text("Rental Motor", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(16.dp))

            // INPUT NAMA
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            // INPUT HARI
            OutlinedTextField(
                value = hari,
                onValueChange = { hari = it },
                label = { Text("Lama Sewa (hari)") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Pilih Motor")

            Row {
                RadioButton(
                    selected = motor == "Scooter",
                    onClick = { motor = "Scooter" }
                )
                Text("Scooter")

                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(
                    selected = motor == "Sport",
                    onClick = { motor = "Sport" }
                )
                Text("Sport")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {

                // ✅ VALIDASI LEBIH AMAN
                val hariInt = hari.toIntOrNull()

                if (nama.isEmpty() || hariInt == null) {
                    showError = true
                } else {
                    val harga = if (motor == "Scooter") 50000 else 100000
                    val total = hariInt * harga

                    navController.navigate("result/$nama/$motor/$hariInt/$total")
                }

            }) {
                Text("Hitung")
            }

            // POPUP ERROR
            if (showError) {
                AlertDialog(
                    onDismissRequest = { showError = false },
                    confirmButton = {
                        Button(onClick = { showError = false }) {
                            Text("OK")
                        }
                    },
                    text = { Text("Input harus diisi dengan benar!") }
                )
            }
        }
    }
}