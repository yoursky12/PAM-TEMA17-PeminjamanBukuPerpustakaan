package com.example.pertemuan5

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pertemuan5.ui.FormPeminjamanViewModel
import com.example.pertemuan5.ui.LayarDaftarPeminjaman
import com.example.pertemuan5.ui.LayarFormPeminjaman

private enum class LayarAktif {
    DAFTAR,
    FORM
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var layarAktif by remember { mutableStateOf(LayarAktif.DAFTAR) }
        val formViewModel: FormPeminjamanViewModel = viewModel { FormPeminjamanViewModel() }

        when (layarAktif) {
            LayarAktif.DAFTAR -> {
                LayarDaftarPeminjaman(
                    onTambahKlik = { layarAktif = LayarAktif.FORM }
                )
            }
            LayarAktif.FORM -> {
                LayarFormPeminjaman(
                    viewModel = formViewModel,
                    onKembali = { layarAktif = LayarAktif.DAFTAR },
                    onSimpanBerhasil = { layarAktif = LayarAktif.DAFTAR }
                )
            }
        }
    }
}
