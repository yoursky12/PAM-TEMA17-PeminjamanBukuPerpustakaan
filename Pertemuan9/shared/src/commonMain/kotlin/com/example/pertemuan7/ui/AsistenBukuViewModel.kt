package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan7.ai.AsistenBuku
import com.example.pertemuan7.ai.SaranBuku
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AsistenBukuUiState {
    data object Kosong : AsistenBukuUiState
    data object Memuat : AsistenBukuUiState
    data class Saran(val isi: SaranBuku) : AsistenBukuUiState
    data class Gagal(val pesan: String) : AsistenBukuUiState
}

class AsistenBukuViewModel(
    private val asisten: AsistenBuku,
) : ViewModel() {

    private val _ui = MutableStateFlow<AsistenBukuUiState>(AsistenBukuUiState.Kosong)
    val ui = _ui.asStateFlow()

    fun minta(deskripsi: String) {
        if (deskripsi.isBlank()) return
        if (_ui.value == AsistenBukuUiState.Memuat) return

        viewModelScope.launch {
            _ui.value = AsistenBukuUiState.Memuat
            _ui.value = asisten.sarankan(deskripsi).fold(
                onSuccess = { AsistenBukuUiState.Saran(it) },
                onFailure = {
                    AsistenBukuUiState.Gagal(
                        "Saran AI belum bisa dibuat. Isi form peminjaman secara manual."
                    )
                },
            )
        }
    }

    fun abaikan() {
        _ui.value = AsistenBukuUiState.Kosong
    }
}

@Composable
fun KartuSaranBuku(
    saran: SaranBuku,
    onPakai: () -> Unit,
    onAbaikan: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text("Saran AI Perpustakaan", fontWeight = FontWeight.Bold)
            Text("Kategori: ${saran.kategori}")
            Text("Lokasi Rak: ${saran.lokasiRak}")
            Text("Durasi Pinjam: ${saran.durasi}")
            if (saran.alasan.isNotBlank()) {
                Text(saran.alasan, fontSize = 12.sp, color = Color.Gray)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = onAbaikan) { Text("Abaikan") }
                Button(onClick = onPakai) { Text("Pakai Saran") }
            }
        }
    }
}
