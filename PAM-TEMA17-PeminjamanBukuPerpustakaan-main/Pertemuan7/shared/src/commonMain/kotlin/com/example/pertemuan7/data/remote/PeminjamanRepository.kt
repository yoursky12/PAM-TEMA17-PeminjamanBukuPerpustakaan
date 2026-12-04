package com.example.pertemuan7.data.remote

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.pertemuan7.db.PerpustakaanDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PeminjamanRepository(
    private val db: PerpustakaanDb,
    private val api: ApiService
) {


    fun pantauSemuaPeminjaman(): Flow<List<Peminjaman>> {
        return db.peminjamanQueries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftarEntity ->

                daftarEntity.map { it.kePeminjaman() }
            }
    }

    suspend fun segarkan() {
        try {

            val dariServer = api.getPeminjaman()

            db.transaction {
                db.peminjamanQueries.hapusSemuaPeminjaman() // Hapus data lama
                dariServer.forEach { dto ->

                    val entity = dto.kePeminjamanEntity()
                    db.peminjamanQueries.simpanPeminjaman(
                        entity.id,
                        entity.namaPeminjam,
                        entity.judulBuku,
                        entity.pengarang,
                        entity.penerbit,
                        entity.tanggalPinjam,
                        entity.status,
                        entity.catatan
                    )
                }
            }
        } catch (e: Exception) {

            throw e
        }
    }

    suspend fun simpanPeminjaman(data: Peminjaman) {
        val entity = data.kePeminjamanEntity()
        db.peminjamanQueries.simpanPeminjaman(
            entity.id, entity.namaPeminjam, entity.judulBuku,
            entity.pengarang, entity.penerbit, entity.tanggalPinjam,
            entity.status, entity.catatan
        )

        try {
            val dto = data.kePeminjamanDto()
            api.tambahPeminjaman(dto)
        } catch (e: Exception) {

            throw e
        }
    }
}