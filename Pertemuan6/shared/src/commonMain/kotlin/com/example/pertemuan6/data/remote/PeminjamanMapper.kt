
package com.example.pertemuan6.data.remote

import com.example.pertemuan6.model.Buku
import com.example.pertemuan6.model.Peminjaman
import com.example.pertemuan6.model.StatusPeminjaman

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
