package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DetailScreen(
    navController: NavController,
    nim: String = "",
    nama: String = "",
    email: String = "",
    alamat: String = ""
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text("Halaman Detail", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        Text("NIM: $nim")
        Text("Nama: $nama")
        Text("Email: $email")
        Text("Alamat: $alamat")
        Spacer(Modifier.height(24.dp))
        Button(onClick = { navController.navigate("login") }, modifier = Modifier.fillMaxWidth()) {
            Text("Logout")
        }
    }
}
