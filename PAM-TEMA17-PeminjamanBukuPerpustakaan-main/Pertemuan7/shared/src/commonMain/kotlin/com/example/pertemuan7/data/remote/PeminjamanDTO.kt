
package com.example.pertemuan7.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class PeminjamanDto(
    val id: String? = null,
    val idPeminjaman: String,
    val namaPeminjam: String,
    val idBuku: String,
    val judulBuku: String,
    val penulis: String,
    val penerbit: String,
    val status: String,
    val denda: Double? = null,
    val catatan: String? = null
)
