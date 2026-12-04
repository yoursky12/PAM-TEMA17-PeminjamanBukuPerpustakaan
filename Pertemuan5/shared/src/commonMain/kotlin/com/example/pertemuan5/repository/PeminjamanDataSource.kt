package com.example.pertemuan5.repository

import com.example.pertemuan5.model.Peminjaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface PeminjamanDataSource {
    val daftarPeminjaman: StateFlow<List<Peminjaman>>
    fun getPeminjamanStatusFlow(): Flow<Peminjaman>
    fun tambahPeminjaman(peminjaman: Peminjaman)
}
