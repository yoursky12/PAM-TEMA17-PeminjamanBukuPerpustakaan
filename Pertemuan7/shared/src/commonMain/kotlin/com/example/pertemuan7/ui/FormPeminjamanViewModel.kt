package com.example.pertemuan7.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan7.data.remote.PeminjamanDto
import com.example.pertemuan7.data.remote.PeminjamanRepository
import com.example.pertemuan7.model.StatusPeminjaman
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class FormPeminjamanViewModel(
    private val sumberOffline: SumberPeminjamanOffline? = null,
) : ViewModel() {

    private val repository = PeminjamanRepository(sumberOffline)

    private val _uiState = MutableStateFlow(FormPeminjamanUiState())
    val uiState: StateFlow<FormPeminjamanUiState> = _uiState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        sumberOffline?.ambilDraf()?.let { draf ->
            _uiState.update {
                it.copy(
                    namaPeminjam = draf.nama_peminjam,
                    judulBuku = draf.judul_buku,
                    pengarang = draf.pengarang,
                    penerbit = draf.penerbit,
                    catatan = draf.catatan,
                )
            }
        }
    }

    private fun simpanDrafOtomatis() {
        val state = _uiState.value
        sumberOffline?.simpanDraf(
            namaPeminjam = state.namaPeminjam,
            judulBuku = state.judulBuku,
            pengarang = state.pengarang,
            penerbit = state.penerbit,
            catatan = state.catatan,
        )
    }

    fun onNamaPeminjamBerubah(nilai: String) {
        _uiState.update { it.copy(namaPeminjam = nilai) }
        simpanDrafOtomatis()
    }

    fun onJudulBukuBerubah(nilai: String) {
        _uiState.update { it.copy(judulBuku = nilai) }
        simpanDrafOtomatis()
    }

    fun onPengarangBerubah(nilai: String) {
        _uiState.update { it.copy(pengarang = nilai) }
        simpanDrafOtomatis()
    }

    fun onPenerbitBerubah(nilai: String) {
        _uiState.update { it.copy(penerbit = nilai) }
        simpanDrafOtomatis()
    }

    fun onCatatanBerubah(nilai: String) {
        _uiState.update { it.copy(catatan = nilai) }
        simpanDrafOtomatis()
    }

    fun onStatusBerubah(status: StatusPeminjaman) {
        _uiState.update { it.copy(status = status) }
    }

    fun resetForm() {
        _uiState.value = FormPeminjamanUiState()
        _error.value = null
    }

    fun simpan(onBerhasil: () -> Unit = {}) {
        val state = _uiState.value
        if (!state.bisaSimpan || _isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val data = PeminjamanDto(
                    idPeminjaman = "P${Random.nextInt(100000, 999999)}",
                    namaPeminjam = state.namaPeminjam.trim(),
                    idBuku = "B${Random.nextInt(100000, 999999)}",
                    judulBuku = state.judulBuku.trim(),
                    penulis = state.pengarang.trim(),
                    penerbit = state.penerbit.trim(),
                    status = state.status.label,
                    denda = null,
                    catatan = state.catatan.trim().ifBlank { null },
                )

                repository.simpanPeminjaman(data)
                sumberOffline?.hapusDraf()
                resetForm()
                onBerhasil()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal menyimpan peminjaman"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
