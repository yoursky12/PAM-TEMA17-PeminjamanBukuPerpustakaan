package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayarDetailPeminjaman(viewModel: DetailPeminjamanViewModel, onKembali: () -> Unit) {
    val peminjaman by viewModel.peminjaman.collectAsState(initial = viewModel.dataAwal)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Peminjaman") },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(IkonKembali, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val item = peminjaman
            if (item == null) {
                Text("Data peminjaman tidak ditemukan.")
            } else {
                Text(item.buku.judul, style = MaterialTheme.typography.headlineSmall)
                LabelStatus(item.status)
                Text(item.status.keterangan, style = MaterialTheme.typography.bodyMedium)
                Text("ID peminjaman: ${item.idPeminjaman}")
                Text("Peminjam: ${item.namaPeminjam}")
                Text("ID buku: ${item.buku.idBuku}")
                Text("Pengarang: ${item.buku.pengarang}")
                Text("Penerbit: ${item.buku.penerbit}")
                item.catatan?.takeIf { it.isNotBlank() }?.let { Text("Catatan: $it") }
                item.denda?.takeIf { it > 0 }?.let { Text("Denda: Rp ${it.toInt()}") }
            }
        }
    }
}
