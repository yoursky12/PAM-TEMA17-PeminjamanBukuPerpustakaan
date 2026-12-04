package com.example.pertemuan7.di

import com.example.pertemuan7.ai.AsistenBuku
import com.example.pertemuan7.ai.AsistenBukuPalsu
import com.example.pertemuan7.ai.AsistenGeminiBuku
import com.example.pertemuan7.ai.buatClientGemini
import com.example.pertemuan7.data.DriverFactory
import com.example.pertemuan7.db.PerpustakaanDb
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import com.example.pertemuan7.ui.AsistenBukuViewModel
import com.example.pertemuan7.ui.DetailPeminjamanViewModel
import com.example.pertemuan7.ui.FormPeminjamanViewModel
import com.example.pertemuan7.viewmodel.PeminjamanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun buatDataModule(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) = module {
    single { buatClientGemini() }
    single<SumberPeminjamanOffline?> {
        driverFactory?.let { SumberPeminjamanOffline(PerpustakaanDb(it.createDriver())) }
    }
    single<AsistenBuku> {
        if (geminiApiKey.isNotBlank()) {
            AsistenGeminiBuku(get(), geminiApiKey)
        } else {
            AsistenBukuPalsu()
        }
    }
}

val dataModule = buatDataModule()

val uiModule = module {
    viewModel { PeminjamanViewModel(getOrNull()) }
    viewModel { FormPeminjamanViewModel(getOrNull()) }
    viewModel { AsistenBukuViewModel(get()) }
    viewModel { (id: String) -> DetailPeminjamanViewModel(id) }
}
