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
    fun uiStateKosongTidakBisaSimpan() {
        assertFalse(FormPeminjamanUiState().bisaSimpan)
    }

    @Test
    fun uiStateNamaHanyaSpasiTidakBisaSimpan() {
        val state = FormPeminjamanUiState(
            namaPeminjam = "   ",
            judulBuku = "Bumi",
            pengarang = "Tere Liye",
            penerbit = "Gramedia",
        )
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun uiStateJudulKosongTidakBisaSimpan() {
        val state = FormPeminjamanUiState(
            namaPeminjam = "Nafisya",
            judulBuku = "   ",
            pengarang = "Tere Liye",
            penerbit = "Gramedia",
        )
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun uiStateSemuaWajibTerisiBisaSimpan() {
        val state = FormPeminjamanUiState(
            namaPeminjam = "Fadilla Andia",
            judulBuku = "Filosofi Teras",
            pengarang = "Henry Manampiring",
            penerbit = "Kompas",
            status = StatusPeminjaman.Dipinjam,
        )
        assertTrue(state.bisaSimpan)
    }

    @Test
    fun viewModelUbahKolomMemperbaruiUiState() {
        val vm = FormPeminjamanViewModel()
        vm.onNamaPeminjamBerubah("Nafisya")
        vm.onJudulBukuBerubah("Bumi")
        vm.onPengarangBerubah("Tere Liye")
        vm.onPenerbitBerubah("Gramedia")

        assertTrue(vm.uiState.value.bisaSimpan)
        assertEquals("Nafisya", vm.uiState.value.namaPeminjam)
    }

    @Test
    fun simpanDitolakJikaFormTidakValid() {
        val vm = FormPeminjamanViewModel()
        var callbackTerpanggil = false

        vm.onNamaPeminjamBerubah("Nafisya")
        vm.onJudulBukuBerubah("Pulang")

        assertFalse(vm.uiState.value.bisaSimpan)
        vm.simpan { callbackTerpanggil = true }
        assertFalse(callbackTerpanggil)
    }

    @Test
    fun resetFormMengosongkanState() {
        val vm = FormPeminjamanViewModel()
        vm.onNamaPeminjamBerubah("Olivia")
        vm.onJudulBukuBerubah("Laut Bercerita")

        vm.resetForm()

        assertEquals(FormPeminjamanUiState(), vm.uiState.value)
        assertFalse(vm.uiState.value.bisaSimpan)
    }
}
