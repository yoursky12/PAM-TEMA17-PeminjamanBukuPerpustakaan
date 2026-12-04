package com.example.pertemuan7.remote

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.pertemuan7.data.local.toModel
import com.example.pertemuan7.data.remote.ApiService
import com.example.pertemuan7.data.remote.PeminjamanDto
import com.example.pertemuan7.data.remote.toModel
import com.example.pertemuan7.db.DrafEntity
import com.example.pertemuan7.db.PerpustakaanDb
import com.example.pertemuan7.model.Peminjaman
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberPeminjamanOffline(
    private val db: PerpustakaanDb,
    private val api: ApiService = ApiService,
) {
    private val q = db.peminjamanQueries
    private val qDraf = db.drafQueries

    fun pantauSemua(): Flow<List<Peminjaman>> =
        q.semua().asFlow().mapToList(Dispatchers.Default).map { rows ->
            rows.map { it.toModel() }
        }

    fun ambilSemuaLokal(): List<Peminjaman> =
        q.semua().executeAsList().map { it.toModel() }

    fun cariById(idPeminjaman: String): Peminjaman? =
        q.byId(idPeminjaman).executeAsOneOrNull()?.toModel()

    suspend fun segarkan() {
        val dariServer = api.getPeminjaman()
        db.transaction {
            q.hapusSemua()
            dariServer.forEach { dto ->
                q.simpan(
                    id_peminjaman = dto.idPeminjaman,
                    nama_peminjam = dto.namaPeminjam,
                    id_buku = dto.idBuku,
                    judul_buku = dto.judulBuku,
                    penulis = dto.penulis,
                    penerbit = dto.penerbit,
                    status = dto.status,
                    denda = dto.denda,
                    catatan = dto.catatan,
                )
            }
        }
    }

    suspend fun simpanPeminjaman(dto: PeminjamanDto): Peminjaman {
        val hasil = try {
            api.tambahPeminjaman(dto)
        } catch (_: Exception) {
            dto
        }
        q.simpan(
            id_peminjaman = hasil.idPeminjaman,
            nama_peminjam = hasil.namaPeminjam,
            id_buku = hasil.idBuku,
            judul_buku = hasil.judulBuku,
            penulis = hasil.penulis,
            penerbit = hasil.penerbit,
            status = hasil.status,
            denda = hasil.denda,
            catatan = hasil.catatan,
        )
        return hasil.toModel()
    }

    fun ambilDraf(): DrafEntity? =
        qDraf.ambil().executeAsOneOrNull()

    fun simpanDraf(
        namaPeminjam: String,
        judulBuku: String,
        pengarang: String,
        penerbit: String,
        catatan: String,
    ) {
        qDraf.simpan(
            nama_peminjam = namaPeminjam,
            judul_buku = judulBuku,
            pengarang = pengarang,
            penerbit = penerbit,
            catatan = catatan,
        )
    }

    fun hapusDraf() {
        qDraf.hapus()
    }
}
