package com.example.pertemuan6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan6.data.remote.PeminjamanRepository
import com.example.pertemuan6.data.remote.toModel
import com.example.pertemuan6.model.Peminjaman
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PeminjamanViewModel : ViewModel() {

    private val repository = PeminjamanRepository()

    private val _daftarPeminjaman =
        MutableStateFlow<List<Peminjaman>>(emptyList())

    val daftarPeminjaman: StateFlow<List<Peminjaman>> =
        _daftarPeminjaman.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun ambilDataPeminjaman() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val hasil = repository.ambilSemuaPeminjaman()
                _daftarPeminjaman.value = hasil.map { it.toModel() }
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal mengambil data"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun tambahPeminjaman(data: com.example.pertemuan6.data.remote.PeminjamanDto) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val hasil = repository.simpanPeminjaman(data)
                val dataBaru = hasil.toModel()

                _daftarPeminjaman.value =
                    _daftarPeminjaman.value + dataBaru

            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal menambahkan peminjaman"
            } finally {
                _isLoading.value = false
            }
        }
    }

}
