package com.example.pertemuan6.repository

import com.example.pertemuan6.model.Peminjaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface PeminjamanDataSource {
    val daftarPeminjaman: StateFlow<List<Peminjaman>>
    fun getPeminjamanStatusFlow(): Flow<Peminjaman>
    fun tambahPeminjaman(peminjaman: Peminjaman)
}
