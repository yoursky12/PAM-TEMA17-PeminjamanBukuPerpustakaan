package com.example.pertemuan7.data.remote

import com.example.pertemuan7.model.Buku
import com.example.pertemuan7.model.Peminjaman
import com.example.pertemuan7.model.StatusPeminjaman

// Fungsi LAMA: Mengubah DTO (dari API) ke Model (untuk UI)
fun PeminjamanDto.toModel(): Peminjaman {
    val statusModel = when (status) {
        "Diajukan" -> StatusPeminjaman.Diajukan
        "Dipinjam" -> StatusPeminjaman.Dipinjam
        "Dikembalikan" -> StatusPeminjaman.Dikembalikan
        else -> StatusPeminjaman.Diajukan
    }

    return Peminjaman(
        idPeminjaman = idPeminjaman,
        namaPeminjam = namaPeminjam,
        buku = Buku(
            idBuku = idBuku,
            judul = judulBuku,
            pengarang = penulis,
            penerbit = penerbit
        ),
        status = statusModel,
        denda = denda,
        catatan = catatan
    )
}