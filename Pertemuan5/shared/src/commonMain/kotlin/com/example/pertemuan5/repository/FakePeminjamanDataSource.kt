package com.example.pertemuan5.repository

import com.example.pertemuan5.model.Buku
import com.example.pertemuan5.model.Peminjaman
import com.example.pertemuan5.model.StatusPeminjaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.update

object FakePeminjamanDataSource : PeminjamanDataSource {
    // 6 Data Dummy (disamakan dengan Pertemuan 4)
    private val dataAwal = listOf(
        Peminjaman(
            "P010",
            "Napisya",
            Buku("B001", "Bumi", "Tere Liye", "Gramedia"),
            StatusPeminjaman.Diajukan,
            catatan = "Persiapan ujian"
        ),
        Peminjaman(
            "P009",
            "Padilla",
            Buku("B002", "Laskar Pelangi", "Andrea Hirata", "Bentang"),
            StatusPeminjaman.Dipinjam
        ),
        Peminjaman(
            "P008",
            "Olip",
            Buku("B003", "Clean Code", "Robert C. Martin", "Prentice Hall"),
            StatusPeminjaman.Dikembalikan,
            denda = 0.0
        ),
        Peminjaman(
            "P007",
            "Kadapi",
            Buku("B004", "Atomic Habits", "James Clear", "Gramedia"),
            StatusPeminjaman.Dipinjam
        ),
        Peminjaman(
            "P006",
            "Prichintia",
            Buku("B005", "Janji", "Tere Liye", "Gramedia"),
            StatusPeminjaman.Diajukan
        ),
        Peminjaman(
            "P005",
            "Palen",
            Buku("B006", "Sapiens", "Yuval Noah Harari", "KPG"),
            StatusPeminjaman.Dikembalikan,
            denda = 5000.0,
            catatan = "Terlambat 1 hari"
        ),
    )

    private val _daftarPeminjaman = MutableStateFlow(urutkanTerbaru(dataAwal))
    override val daftarPeminjaman: StateFlow<List<Peminjaman>> = _daftarPeminjaman.asStateFlow()

    override fun getPeminjamanStatusFlow(): Flow<Peminjaman> {
        return _daftarPeminjaman.value.asFlow()
    }

    override fun tambahPeminjaman(peminjaman: Peminjaman) {
        _daftarPeminjaman.update { daftarSaatIni ->
            urutkanTerbaru(listOf(peminjaman) + daftarSaatIni)
        }
    }

    fun getTerbaru(): List<Peminjaman> {
        return _daftarPeminjaman.value
    }

    fun generateIdPeminjaman(): String {
        val maxNomor = _daftarPeminjaman.value
            .mapNotNull { it.idPeminjaman.removePrefix("P").toIntOrNull() }
            .maxOrNull() ?: 0
        val nomorBaru = maxNomor + 1
        return "P${nomorBaru.toString().padStart(3, '0')}"
    }

    fun generateIdBuku(): String {
        val maxNomor = _daftarPeminjaman.value
            .mapNotNull { it.buku.idBuku.removePrefix("B").toIntOrNull() }
            .maxOrNull() ?: 0
        val nomorBaru = maxNomor + 1
        return "B${nomorBaru.toString().padStart(3, '0')}"
    }

    fun resetData() {
        _daftarPeminjaman.value = urutkanTerbaru(dataAwal)
    }

    private fun urutkanTerbaru(daftar: List<Peminjaman>): List<Peminjaman> {
        return daftar.sortedByDescending { item ->
            item.idPeminjaman.removePrefix("P").toIntOrNull() ?: 0
        }
    }
}
