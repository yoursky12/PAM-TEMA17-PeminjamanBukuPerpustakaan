package com.example.pertemuan7

import com.example.pertemuan7.platform.PengambilFotoBukuPalsu
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PengambilFotoBukuPalsuTest {

    @Test
    fun izinDiberikanMengembalikanFoto() = runBlocking {
        val fake = PengambilFotoBukuPalsu(izinDiberikan = true)
        val hasil = fake.ambilFoto()
        assertNotNull(hasil)
        assertTrue(hasil.isNotEmpty())
    }

    @Test
    fun izinDitolakMengembalikanNullDanBisaBukaPengaturan() = runBlocking {
        val fake = PengambilFotoBukuPalsu(izinDiberikan = false)
        assertNull(fake.ambilFoto())

        fake.bukaPengaturan()
        assertTrue(fake.pengaturanDibuka)
    }
}
