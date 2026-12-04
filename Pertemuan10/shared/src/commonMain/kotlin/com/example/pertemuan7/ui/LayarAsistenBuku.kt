package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LayarAsistenBuku(
    vm: AsistenBukuViewModel = koinViewModel(),
) {
    var deskripsi by rememberSaveable { mutableStateOf("") }
    var saranDipakai by rememberSaveable { mutableStateOf<String?>(null) }
    val uiState by vm.ui.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Asisten AI Perpustakaan",
            style = MaterialTheme.typography.headlineSmall,
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi Kebutuhan Buku") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2,
        )

        Button(
            onClick = {
                saranDipakai = null
                vm.minta(deskripsi)
            },
            enabled = deskripsi.isNotBlank() && uiState != AsistenBukuUiState.Memuat,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (uiState == AsistenBukuUiState.Memuat) "Memuat..." else "Minta Saran AI")
        }

        when (val state = uiState) {
            AsistenBukuUiState.Kosong -> {
                Text("Tulis kebutuhan buku lalu tekan Minta Saran AI.")
            }
            AsistenBukuUiState.Memuat -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    CircularProgressIndicator()
                    Text("Meminta saran AI...")
                }
            }
            is AsistenBukuUiState.Saran -> {
                KartuSaranBuku(
                    saran = state.isi,
                    onPakai = {
                        saranDipakai = "Saran dipakai: ${state.isi.kategori} | ${state.isi.lokasiRak} | ${state.isi.durasi}"
                        vm.abaikan()
                    },
                    onAbaikan = {
                        saranDipakai = null
                        vm.abaikan()
                    },
                )
            }
            is AsistenBukuUiState.Gagal -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(state.pesan, color = MaterialTheme.colorScheme.error)
                    OutlinedButton(onClick = { vm.minta(deskripsi) }) {
                        Text("Coba Lagi")
                    }
                }
            }
        }

        saranDipakai?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
    }
}
