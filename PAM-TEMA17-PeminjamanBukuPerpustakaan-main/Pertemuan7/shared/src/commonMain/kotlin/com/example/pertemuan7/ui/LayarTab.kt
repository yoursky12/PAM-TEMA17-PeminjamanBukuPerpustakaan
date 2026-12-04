package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pertemuan7.model.StatusPeminjaman
import com.example.pertemuan7.repository.FakePeminjamanDataSource

@Composable
fun LayarBeranda() {
    val daftar by FakePeminjamanDataSource.daftarPeminjaman.collectAsState()
    val jumlahPerStatus = daftar.groupingBy { it.status }.eachCount()

    LayarTab("Beranda") {
        Text("Ringkasan Peminjaman", style = MaterialTheme.typography.headlineSmall)
        Text("Total peminjaman: ${daftar.size}")
        StatusPeminjaman.semuaStatus.forEach { status ->
            Text("${status.label}: ${jumlahPerStatus[status] ?: 0}")
        }
    }
}

@Composable
fun LayarProfil() {
    LayarTab("Profil") {
        Text("Peminjaman Buku Perpustakaan", style = MaterialTheme.typography.headlineSmall)
        Text("Tema 17 · Pengembangan Aplikasi Mobile")
        Text("Nafisya Ghalia")
        Text("Frichintia Niken G. N.")
        Text("Olivia")
        Text("Fadilla Andia Putri")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LayarTab(judul: String, konten: @Composable () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text(judul) }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            konten()
        }
    }
}
