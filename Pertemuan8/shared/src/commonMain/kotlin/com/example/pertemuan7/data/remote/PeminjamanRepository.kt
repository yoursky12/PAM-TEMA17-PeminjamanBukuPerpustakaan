package com.example.pertemuan7.data.remote

import com.example.pertemuan7.model.Peminjaman
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import kotlinx.coroutines.flow.Flow

class PeminjamanRepository(
    private val sumberOffline: SumberPeminjamanOffline? = null,
) {
    fun pantauSemua(): Flow<List<Peminjaman>>? =
        sumberOffline?.pantauSemua()

    suspend fun segarkan() {
        sumberOffline?.segarkan()
    }

    suspend fun ambilSemuaPeminjaman(): List<PeminjamanDto> =
        ApiService.getPeminjaman()

    suspend fun simpanPeminjaman(data: PeminjamanDto): PeminjamanDto {
        return if (sumberOffline != null) {
            sumberOffline.simpanPeminjaman(data)
            data
        } else {
            ApiService.tambahPeminjaman(data)
        }
    }
}
