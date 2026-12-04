package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.example.pertemuan7.model.StatusPeminjaman
import com.example.pertemuan7.platform.TombolFotoBuktiBuku
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayarFormPeminjaman(
    viewModel: FormPeminjamanViewModel = koinViewModel(),
    asistenViewModel: AsistenBukuViewModel? = koinViewModel(),
    onKembali: () -> Unit,
    onSimpanBerhasil: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val asistenState = asistenViewModel?.ui?.collectAsState()?.value ?: AsistenBukuUiState.Kosong
    var fotoBukti by remember { mutableStateOf<ByteArray?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Peminjaman Buku") },
                navigationIcon = {
                    IconButton(onClick = onKembali) {
                        Icon(
                            imageVector = IkonKembali,
                            contentDescription = "Kembali"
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
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Lengkapi data peminjaman buku perpustakaan di bawah ini.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            KolomTeks(
                label = "Nama Peminjam *",
                nilai = uiState.namaPeminjam,
                onNilaiBerubah = viewModel::onNamaPeminjamBerubah,
                placeholder = "Contoh: Nafisya Ghalia"
            )

            KolomTeks(
                label = "Judul Buku *",
                nilai = uiState.judulBuku,
                onNilaiBerubah = viewModel::onJudulBukuBerubah,
                placeholder = "Contoh: Bumi"
            )

            KolomTeks(
                label = "Pengarang *",
                nilai = uiState.pengarang,
                onNilaiBerubah = viewModel::onPengarangBerubah,
                placeholder = "Contoh: Tere Liye"
            )

            KolomTeks(
                label = "Penerbit *",
                nilai = uiState.penerbit,
                onNilaiBerubah = viewModel::onPenerbitBerubah,
                placeholder = "Contoh: Gramedia"
            )

            KolomTeks(
                label = "Catatan (Opsional)",
                nilai = uiState.catatan,
                onNilaiBerubah = viewModel::onCatatanBerubah,
                placeholder = "Contoh: Persiapan ujian",
                singleLine = false
            )

            if (asistenViewModel != null) {
                OutlinedButton(
                    onClick = {
                        val deskripsi = listOf(uiState.judulBuku, uiState.catatan)
                            .filter { it.isNotBlank() }
                            .joinToString(" - ")
                        asistenViewModel.minta(deskripsi)
                    },
                    enabled = (uiState.judulBuku.isNotBlank() || uiState.catatan.isNotBlank()) &&
                        asistenState != AsistenBukuUiState.Memuat,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(if (asistenState == AsistenBukuUiState.Memuat) "Meminta Saran AI..." else "Minta Saran AI")
                }

                when (val s = asistenState) {
                    AsistenBukuUiState.Kosong -> Unit
                    AsistenBukuUiState.Memuat -> {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularProgressIndicator()
                            Text("Menganalisis kebutuhan buku...")
                        }
                    }
                    is AsistenBukuUiState.Saran -> {
                        KartuSaranBuku(
                            saran = s.isi,
                            onPakai = {
                                viewModel.onCatatanBerubah(
                                    "Kategori: ${s.isi.kategori}, Rak: ${s.isi.lokasiRak}, Durasi: ${s.isi.durasi}"
                                )
                                asistenViewModel.abaikan()
                            },
                            onAbaikan = { asistenViewModel.abaikan() },
                        )
                    }
                    is AsistenBukuUiState.Gagal -> {
                        Text(s.pesan, color = MaterialTheme.colorScheme.error)
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Status Peminjaman",
                    style = MaterialTheme.typography.labelLarge
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatusPeminjaman.semuaStatus.forEach { pilihanStatus ->
                        FilterChip(
                            selected = uiState.status == pilihanStatus,
                            onClick = { viewModel.onStatusBerubah(pilihanStatus) },
                            label = { Text(pilihanStatus.label) }
                        )
                    }
                }
            }

            if (!uiState.bisaSimpan) {
                Text(
                    text = "* Kolom bertanda bintang wajib diisi sebelum menyimpan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            TombolFotoBuktiBuku(onFoto = { fotoBukti = it })

            fotoBukti?.let { bytes ->
                Text(
                    text = "Foto bukti buku terlampir (${bytes.size / 1024} KB)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                error?.let {
                    Text(
                        text = "Gagal: $it",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                OutlinedButton(
                    onClick = {
                        viewModel.resetForm()
                        onKembali()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Batal")
                }

                Button(
                    onClick = {
                        viewModel.simpan(onBerhasil = onSimpanBerhasil)
                    },
                    enabled = uiState.bisaSimpan && !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isLoading) "Menyimpan..." else "Simpan")
                }
            }
        }
    }
}

internal val IkonKembali: ImageVector by lazy {
    ImageVector.Builder(
        name = "Kembali",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(20f, 11f)
            horizontalLineTo(7.83f)
            lineTo(13.42f, 5.41f)
            lineTo(12f, 4f)
            lineTo(4f, 12f)
            lineTo(12f, 20f)
            lineTo(13.41f, 18.59f)
            lineTo(7.83f, 13f)
            horizontalLineTo(20f)
            close()
        }
    }.build()
}
