package com.example.pertemuan7

import com.example.pertemuan7.model.StatusPeminjaman
import com.example.pertemuan7.ui.FormPeminjamanUiState
import com.example.pertemuan7.ui.FormPeminjamanViewModel
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormPeminjamanViewModelTest {

    @Test
    fun bisaSimpanHarusFalseJikaKolomWajibBelumLengkap() {
        val stateKosong = FormPeminjamanUiState()
        assertFalse(stateKosong.bisaSimpan)

        val stateSpasi = FormPeminjamanUiState(
            namaPeminjam = "   ",
            judulBuku = "Bumi",
            pengarang = "Tere Liye",
            penerbit = "Gramedia",
        )
        assertFalse(stateSpasi.bisaSimpan)
    }

    @Test
    fun bisaSimpanTrueJikaSemuaKolomWajibTerisi() {
        val stateValid = FormPeminjamanUiState(
            namaPeminjam = "Fadilla Andia",
            judulBuku = "Filosofi Teras",
            pengarang = "Henry Manampiring",
            penerbit = "Kompas",
            status = StatusPeminjaman.Dipinjam,
        )
        assertTrue(stateValid.bisaSimpan)
    }

    @Test
    fun simpanDitolakJikaFormTidakValid() {
        val viewModel = FormPeminjamanViewModel()
        var callbackTerpanggil = false

        viewModel.onNamaPeminjamBerubah("Nafisya")
        viewModel.onJudulBukuBerubah("Pulang")

        assertFalse(viewModel.uiState.value.bisaSimpan)
        viewModel.simpan { callbackTerpanggil = true }
        assertFalse(callbackTerpanggil)
    }

    @Test
    fun resetFormMengosongkanState() {
        val viewModel = FormPeminjamanViewModel()
        viewModel.onNamaPeminjamBerubah("Olivia")
        viewModel.onJudulBukuBerubah("Laut Bercerita")

        viewModel.resetForm()

        assertEquals(FormPeminjamanUiState(), viewModel.uiState.value)
        assertFalse(viewModel.uiState.value.bisaSimpan)
    }
}
