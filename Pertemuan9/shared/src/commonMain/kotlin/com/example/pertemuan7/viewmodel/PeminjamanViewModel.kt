package com.example.pertemuan7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan7.data.remote.PeminjamanDto
import com.example.pertemuan7.data.remote.PeminjamanRepository
import com.example.pertemuan7.data.remote.toModel
import com.example.pertemuan7.model.Peminjaman
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PeminjamanViewModel(
    private val sumberOffline: SumberPeminjamanOffline? = null,
) : ViewModel() {

    private val repository = PeminjamanRepository(sumberOffline)

    private val _daftarPeminjaman = MutableStateFlow<List<Peminjaman>>(emptyList())
    val daftarPeminjaman: StateFlow<List<Peminjaman>> = _daftarPeminjaman.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        if (sumberOffline != null) {
            viewModelScope.launch {
                sumberOffline.pantauSemua().collect { list ->
                    _daftarPeminjaman.value = list
                }
            }
        }
    }

    fun ambilDataPeminjaman() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                if (sumberOffline != null) {
                    sumberOffline.segarkan()
                } else {
                    val hasil = repository.ambilSemuaPeminjaman()
                    _daftarPeminjaman.value = hasil.map { it.toModel() }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (_daftarPeminjaman.value.isEmpty()) {
                    _error.value = e.message ?: "Gagal mengambil data"
                }
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun tambahPeminjaman(data: PeminjamanDto) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val hasil = repository.simpanPeminjaman(data)
                if (sumberOffline == null) {
                    _daftarPeminjaman.value = _daftarPeminjaman.value + hasil.toModel()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal menambahkan peminjaman"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
