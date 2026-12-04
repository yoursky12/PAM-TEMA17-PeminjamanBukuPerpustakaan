package com.example.pertemuan7

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.pertemuan7.ai.AsistenBukuPalsu
import com.example.pertemuan7.data.DriverFactory
import com.example.pertemuan7.db.PerpustakaanDb
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import com.example.pertemuan7.ui.AsistenBukuViewModel
import com.example.pertemuan7.ui.FormPeminjamanViewModel
import com.example.pertemuan7.ui.LayarAsistenBuku
import com.example.pertemuan7.ui.LayarDaftarPeminjaman
import com.example.pertemuan7.ui.LayarFormPeminjaman
import com.example.pertemuan7.viewmodel.PeminjamanViewModel
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class LayarPerpustakaanUiTest {

    @Test
    fun ujiLayarFormTombolSimpanAktifSetelahWajibDiisi() = runComposeUiTest {
        setContent {
            LayarFormPeminjaman(
                viewModel = FormPeminjamanViewModel(),
                asistenViewModel = AsistenBukuViewModel(AsistenBukuPalsu()),
                onKembali = {},
                onSimpanBerhasil = {},
            )
        }

        onNodeWithText("Simpan").assertIsNotEnabled()

        onNodeWithText("Nama Peminjam *").performTextInput("Nafisya")
        onNodeWithText("Judul Buku *").performTextInput("Bumi")
        onNodeWithText("Pengarang *").performTextInput("Tere Liye")
        onNodeWithText("Penerbit *").performTextInput("Gramedia")

        onNodeWithText("Simpan").assertIsEnabled()
    }

    @Test
    fun ujiLayarDaftarMenampilkanJudulDanTombolTambah() = runComposeUiTest {
        val db = PerpustakaanDb(DriverFactory().createDriver())
        val sumber = SumberPeminjamanOffline(db)
        var tombolTambahDiklik = false

        setContent {
            LayarDaftarPeminjaman(
                onTambahKlik = { tombolTambahDiklik = true },
                onPeminjamanKlik = {},
                peminjamanViewModel = PeminjamanViewModel(sumber),
            )
        }

        onNodeWithText("Daftar Peminjaman Buku").assertIsDisplayed()
        onNodeWithContentDescription("Tambah Peminjaman").performClick()

        assertTrue(tombolTambahDiklik)
    }

    @Test
    fun ujiLayarAiTombolMintaSaranAktifSetelahDeskripsiDiisi() = runComposeUiTest {
        setContent {
            LayarAsistenBuku(
                vm = AsistenBukuViewModel(AsistenBukuPalsu()),
            )
        }

        onNodeWithText("Minta Saran AI").assertIsNotEnabled()

        onNodeWithText("Deskripsi Kebutuhan Buku").performTextInput("Butuh buku belajar Kotlin untuk praktikum")

        onNodeWithText("Minta Saran AI").assertIsEnabled()
    }
}
