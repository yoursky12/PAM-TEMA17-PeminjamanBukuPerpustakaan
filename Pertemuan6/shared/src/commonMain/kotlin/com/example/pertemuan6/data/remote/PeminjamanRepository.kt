package com.example.pertemuan6.data.remote

class PeminjamanRepository {

    suspend fun ambilSemuaPeminjaman(): List<PeminjamanDto> {
        return ApiService.getPeminjaman()
    }

    suspend fun simpanPeminjaman(
        data: PeminjamanDto
    ): PeminjamanDto {
        return ApiService.tambahPeminjaman(data)
    }
}
