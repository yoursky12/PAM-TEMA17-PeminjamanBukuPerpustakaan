package com.example.pertemuan7.model

sealed class StatusPeminjaman(val keterangan: String) {
    data object Diajukan : StatusPeminjaman("Pengajuan peminjaman sedang diproses")
    data object Dipinjam : StatusPeminjaman("Buku berhasil dipinjam dan dibawa")
    data object Dikembalikan : StatusPeminjaman("Buku telah dikembalikan ke perpustakaan")

    val label: String
        get() = when (this) {
            is Diajukan -> "Diajukan"
            is Dipinjam -> "Dipinjam"
            is Dikembalikan -> "Dikembalikan"
        }

    companion object {
        val semuaStatus: List<StatusPeminjaman> = listOf(Diajukan, Dipinjam, Dikembalikan)
    }
}
