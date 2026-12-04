package com.example.pertemuan7

import com.example.pertemuan7.ai.AsistenBukuGagal
import com.example.pertemuan7.ai.AsistenBukuPalsu
import com.example.pertemuan7.ui.AsistenBukuUiState
import com.example.pertemuan7.ui.AsistenBukuViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenBukuViewModelTest {

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    @Test
    fun kondisiAwalAsistenKosong() {
        val vm = AsistenBukuViewModel(AsistenBukuPalsu())
        assertIs<AsistenBukuUiState.Kosong>(vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        val vm = AsistenBukuViewModel(AsistenBukuPalsu())
        vm.minta("Butuh buku Kotlin untuk praktikum")
        advanceUntilIdle()

        val state = assertIs<AsistenBukuUiState.Saran>(vm.ui.value)
        assertEquals("Pemrograman", state.isi.kategori)
        assertEquals("14 Hari", state.isi.durasi)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        val vm = AsistenBukuViewModel(AsistenBukuGagal("kuota habis"))
        vm.minta("Butuh buku jaringan")
        advanceUntilIdle()

        assertIs<AsistenBukuUiState.Gagal>(vm.ui.value)
    }
}
