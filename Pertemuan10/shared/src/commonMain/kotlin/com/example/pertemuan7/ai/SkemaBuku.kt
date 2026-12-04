package com.example.pertemuan7.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranBuku(
    val kategori: String,
    val lokasiRak: String,
    val durasi: String,
    val alasan: String = "",
)

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null,
)

val SKEMA_SARAN_BUKU = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema("STRING", enum = KATEGORI_BUKU),
        "lokasiRak" to Skema("STRING", enum = LOKASI_RAK),
        "durasi" to Skema("STRING", enum = DURASI_PINJAM),
        "alasan" to Skema("STRING"),
    ),
    required = listOf("kategori", "lokasiRak", "durasi"),
)
