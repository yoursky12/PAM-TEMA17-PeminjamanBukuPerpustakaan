package com.example.pertemuan7

import com.example.pertemuan7.ai.DURASI_PINJAM
import com.example.pertemuan7.ai.KATEGORI_BUKU
import com.example.pertemuan7.ai.LOKASI_RAK
import com.example.pertemuan7.ai.SKEMA_SARAN_BUKU
import com.example.pertemuan7.ai.SaranBuku
import com.example.pertemuan7.ai.permintaanBuku
import com.example.pertemuan7.ai.susunPromptPeminjamanBuku
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AsistenBukuTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun promptSkemaDanDecodeSaranBukuValid() {
        val deskripsi = "Butuh buku Kotlin untuk praktikum 2 minggu"
        val prompt = susunPromptPeminjamanBuku(deskripsi)
        assertTrue(prompt.trimEnd().endsWith("Deskripsi kebutuhan peminjam: $deskripsi"))

        val req = permintaanBuku(prompt)
        assertEquals("application/json", req.generationConfig.responseMimeType)
        assertEquals("OBJECT", req.generationConfig.responseSchema.type)
        assertEquals(KATEGORI_BUKU, SKEMA_SARAN_BUKU.properties?.get("kategori")?.enum)
        assertEquals(LOKASI_RAK, SKEMA_SARAN_BUKU.properties?.get("lokasiRak")?.enum)
        assertEquals(DURASI_PINJAM, SKEMA_SARAN_BUKU.properties?.get("durasi")?.enum)

        val raw = """{"kategori":"Pemrograman","lokasiRak":"Rak A - Informatika","durasi":"14 Hari","alasan":"Tersedia di Rak A"}"""
        val saran = json.decodeFromString<SaranBuku>(raw)
        assertEquals("Pemrograman", saran.kategori)
        assertEquals("14 Hari", saran.durasi)
    }
}
