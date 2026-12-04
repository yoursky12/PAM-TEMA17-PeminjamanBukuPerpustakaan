package com.example.pertemuan7

import com.example.pertemuan7.data.DriverFactory
import com.example.pertemuan7.db.PerpustakaanDb
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class PerpustakaanDbTest {

    @Test
    fun ujiQueryPeminjamanDanDraf() {
        val db = PerpustakaanDb(DriverFactory().createDriver())
        val sumber = SumberPeminjamanOffline(db)
        val q = db.peminjamanQueries

        q.simpan("P001", "Ani", "B001", "Kotlin Multiplatform", "JetBrains", "O'Reilly", "Dipinjam", null, "2 minggu")
        q.simpan("P002", "Budi", "B002", "Clean Architecture", "Robert Martin", "Prentice", "Diajukan", null, null)

        val semua = sumber.ambilSemuaLokal()
        assertEquals(2, semua.size)
        assertEquals("Ani", sumber.cariById("P001")?.namaPeminjam)

        sumber.simpanDraf("Citra", "Algoritma", "Cormen", "MIT Press", "Untuk praktikum")
        val draf = sumber.ambilDraf()
        assertNotNull(draf)
        assertEquals("Citra", draf.nama_peminjam)
        assertEquals("Algoritma", draf.judul_buku)

        sumber.hapusDraf()
        assertNull(sumber.ambilDraf())

        q.hapusSemua()
        assertEquals(0, sumber.ambilSemuaLokal().size)
    }
}
