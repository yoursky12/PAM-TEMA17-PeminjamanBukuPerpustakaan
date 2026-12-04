package com.example.pertemuan7.data.local

import com.example.pertemuan7.db.PeminjamanEntity
import com.example.pertemuan7.model.Buku
import com.example.pertemuan7.model.Peminjaman
import com.example.pertemuan7.model.StatusPeminjaman

fun PeminjamanEntity.toModel(): Peminjaman {
    val statusModel = when (status) {
        "Diajukan" -> StatusPeminjaman.Diajukan
        "Dipinjam" -> StatusPeminjaman.Dipinjam
        "Dikembalikan" -> StatusPeminjaman.Dikembalikan
        else -> StatusPeminjaman.Diajukan
    }

    return Peminjaman(
        idPeminjaman = id_peminjaman,
        namaPeminjam = nama_peminjam,
        buku = Buku(
            idBuku = id_buku,
            judul = judul_buku,
            pengarang = penulis,
            penerbit = penerbit,
        ),
        status = statusModel,
        denda = denda,
        catatan = catatan,
    )
}

fun Peminjaman.toEntity(): PeminjamanEntity {
    return PeminjamanEntity(
        id_peminjaman = idPeminjaman,
        nama_peminjam = namaPeminjam,
        id_buku = buku.idBuku,
        judul_buku = buku.judul,
        penulis = buku.pengarang,
        penerbit = buku.penerbit,
        status = status.label,
        denda = denda,
        catatan = catatan,
    )
}
