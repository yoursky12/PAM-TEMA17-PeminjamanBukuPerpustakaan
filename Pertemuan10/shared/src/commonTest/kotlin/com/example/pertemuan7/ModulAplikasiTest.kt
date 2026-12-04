package com.example.pertemuan7

import com.example.pertemuan7.ai.AsistenBuku
import com.example.pertemuan7.ai.AsistenBukuGagal
import com.example.pertemuan7.di.uiModule
import com.example.pertemuan7.ui.AsistenBukuUiState
import com.example.pertemuan7.ui.AsistenBukuViewModel
import com.example.pertemuan7.ui.FormPeminjamanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

val modulUjiBuku = module {
    single<AsistenBuku> { AsistenBukuGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin {
            modules(uiModule, modulUjiBuku)
        }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormPeminjamanViewModel>()
        assertFalse(vm.uiState.value.bisaSimpan)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenBukuViewModel>()
        assertIs<AsistenBukuUiState.Kosong>(vm.ui.value)
    }
}
