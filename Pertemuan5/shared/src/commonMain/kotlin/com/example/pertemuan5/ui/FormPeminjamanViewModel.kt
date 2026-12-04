package com.example.pertemuan5.ui

import androidx.lifecycle.ViewModel
import com.example.pertemuan5.model.Buku
import com.example.pertemuan5.model.Peminjaman
import com.example.pertemuan5.model.StatusPeminjaman
import com.example.pertemuan5.repository.FakePeminjamanDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FormPeminjamanViewModel(
    private val dataSource: FakePeminjamanDataSource = FakePeminjamanDataSource
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormPeminjamanUiState())
    val uiState: StateFlow<FormPeminjamanUiState> = _uiState.asStateFlow()

    fun onNamaPeminjamBerubah(nilai: String) {
        _uiState.update { it.copy(namaPeminjam = nilai) }
    }

    fun onJudulBukuBerubah(nilai: String) {
        _uiState.update { it.copy(judulBuku = nilai) }
    }

    fun onPengarangBerubah(nilai: String) {
        _uiState.update { it.copy(pengarang = nilai) }
    }

    fun onPenerbitBerubah(nilai: String) {
        _uiState.update { it.copy(penerbit = nilai) }
    }

    fun onCatatanBerubah(nilai: String) {
        _uiState.update { it.copy(catatan = nilai) }
    }

    fun onStatusBerubah(status: StatusPeminjaman) {
        _uiState.update { it.copy(status = status) }
    }

    fun resetForm() {
        _uiState.value = FormPeminjamanUiState()
    }

    /**
     * Menyimpan data peminjaman baru hanya bila state form valid (`bisaSimpan == true`).
     * Mengembalikan `true` jika berhasil disimpan, atau `false` jika tidak valid.
     */
    fun simpan(onBerhasil: () -> Unit = {}): Boolean {
        val stateSaatIni = _uiState.value
        if (!stateSaatIni.bisaSimpan) {
            return false
        }

        val bukuBaru = Buku(
            idBuku = dataSource.generateIdBuku(),
            judul = stateSaatIni.judulBuku.trim(),
            pengarang = stateSaatIni.pengarang.trim(),
            penerbit = stateSaatIni.penerbit.trim()
        )

        val peminjamanBaru = Peminjaman(
            idPeminjaman = dataSource.generateIdPeminjaman(),
            namaPeminjam = stateSaatIni.namaPeminjam.trim(),
            buku = bukuBaru,
            status = stateSaatIni.status,
            catatan = stateSaatIni.catatan.trim().ifBlank { null }
        )

        dataSource.tambahPeminjaman(peminjamanBaru)
        resetForm()
        onBerhasil()
        return true
    }
}
