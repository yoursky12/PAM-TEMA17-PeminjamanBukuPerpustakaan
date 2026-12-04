package com.example.pertemuan5

import com.example.pertemuan5.model.StatusPeminjaman
import com.example.pertemuan5.repository.FakePeminjamanDataSource
import com.example.pertemuan5.ui.FormPeminjamanUiState
import com.example.pertemuan5.ui.FormPeminjamanViewModel
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FormPeminjamanViewModelTest {

    @BeforeTest
    fun setUp() {
        FakePeminjamanDataSource.resetData()
    }

    @Test
    fun bisaSimpanHarusFalseJikaKolomWajibBelumLengkap() {
        val stateKosong = FormPeminjamanUiState()
        assertFalse(stateKosong.bisaSimpan)

        val stateSpasi = FormPeminjamanUiState(
            namaPeminjam = "   ",
            judulBuku = "Bumi",
            pengarang = "Tere Liye",
            penerbit = "Gramedia"
        )
        assertFalse(stateSpasi.bisaSimpan)
    }

    @Test
    fun simpanDitolakJikaFormTidakValid() {
        val viewModel = FormPeminjamanViewModel()
        val jumlahAwal = FakePeminjamanDataSource.daftarPeminjaman.value.size
        var callbackTerpanggil = false

        viewModel.onNamaPeminjamBerubah("Nafisya")
        viewModel.onJudulBukuBerubah("Pulang")
        // pengarang dan penerbit masih kosong

        assertFalse(viewModel.uiState.value.bisaSimpan)
        val hasil = viewModel.simpan { callbackTerpanggil = true }

        assertFalse(hasil)
        assertFalse(callbackTerpanggil)
        assertEquals(jumlahAwal, FakePeminjamanDataSource.daftarPeminjaman.value.size)
    }

    @Test
    fun simpanBerhasilMenambahDataKeDaftarDanResetForm() {
        val viewModel = FormPeminjamanViewModel()
        val jumlahAwal = FakePeminjamanDataSource.daftarPeminjaman.value.size
        var callbackTerpanggil = false

        viewModel.onNamaPeminjamBerubah("  Fadilla Andia  ")
        viewModel.onJudulBukuBerubah("  Filosofi Teras  ")
        viewModel.onPengarangBerubah("  Henry Manampiring  ")
        viewModel.onPenerbitBerubah("  Kompas  ")
        viewModel.onCatatanBerubah("  Untuk referensi tugas  ")
        viewModel.onStatusBerubah(StatusPeminjaman.Dipinjam)

        assertTrue(viewModel.uiState.value.bisaSimpan)
        val hasil = viewModel.simpan { callbackTerpanggil = true }

        assertTrue(hasil)
        assertTrue(callbackTerpanggil)

        val daftarTerbaru = FakePeminjamanDataSource.daftarPeminjaman.value
        assertEquals(jumlahAwal + 1, daftarTerbaru.size)

        val itemBaru = daftarTerbaru.first()
        assertEquals("P011", itemBaru.idPeminjaman)
        assertEquals("B007", itemBaru.buku.idBuku)
        assertEquals("Fadilla Andia", itemBaru.namaPeminjam)
        assertEquals("Filosofi Teras", itemBaru.buku.judul)
        assertEquals("Henry Manampiring", itemBaru.buku.pengarang)
        assertEquals("Kompas", itemBaru.buku.penerbit)
        assertEquals(StatusPeminjaman.Dipinjam, itemBaru.status)
        assertEquals("Untuk referensi tugas", itemBaru.catatan)

        // Form harus kembali kosong setelah simpan berhasil
        assertEquals(FormPeminjamanUiState(), viewModel.uiState.value)
        assertFalse(viewModel.uiState.value.bisaSimpan)
    }

    @Test
    fun catatanKosongDisimpanSebagaiNull() {
        val viewModel = FormPeminjamanViewModel()
        viewModel.onNamaPeminjamBerubah("Olivia")
        viewModel.onJudulBukuBerubah("Laut Bercerita")
        viewModel.onPengarangBerubah("Leila S. Chudori")
        viewModel.onPenerbitBerubah("KPG")
        viewModel.onCatatanBerubah("   ")

        assertTrue(viewModel.simpan())
        assertNull(FakePeminjamanDataSource.daftarPeminjaman.value.first().catatan)
    }
}
