package com.example.pertemuan7

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pertemuan7.ai.AsistenBuku
import com.example.pertemuan7.ai.AsistenBukuPalsu
import com.example.pertemuan7.ai.AsistenGeminiBuku
import com.example.pertemuan7.ai.buatClientGemini
import com.example.pertemuan7.data.DriverFactory
import com.example.pertemuan7.db.PerpustakaanDb
import com.example.pertemuan7.remote.SumberPeminjamanOffline
import com.example.pertemuan7.ui.AsistenBukuViewModel
import com.example.pertemuan7.viewmodel.PeminjamanViewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.pertemuan7.ui.DetailPeminjamanViewModel
import com.example.pertemuan7.ui.FormPeminjamanViewModel
import com.example.pertemuan7.ui.LayarBeranda
import com.example.pertemuan7.ui.LayarDaftarPeminjaman
import com.example.pertemuan7.ui.LayarDetailPeminjaman
import com.example.pertemuan7.ui.LayarFormPeminjaman
import com.example.pertemuan7.ui.LayarProfil
import kotlinx.serialization.Serializable

@Serializable
internal data object Daftar

@Serializable
internal data object Beranda

@Serializable
internal data object Profil

@Serializable
internal data class Detail(val id: String)

@Serializable
internal data object Form

private val tabUtama = listOf(Daftar to "Daftar", Beranda to "Beranda", Profil to "Profil")

@Composable
fun App(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) {
    MaterialTheme {
        val sumberOffline = remember(driverFactory) {
            driverFactory?.let {
                SumberPeminjamanOffline(PerpustakaanDb(it.createDriver()))
            }
        }
        val asistenBuku: AsistenBuku = remember(geminiApiKey) {
            if (geminiApiKey.isNotBlank()) {
                AsistenGeminiBuku(buatClientGemini(), geminiApiKey)
            } else {
                AsistenBukuPalsu()
            }
        }
        val navController = rememberNavController()
        val entry by navController.currentBackStackEntryAsState()
        val tujuan = entry?.destination

        Scaffold(
            bottomBar = {
                if (tabUtama.any { (rute, _) -> tujuan?.hasRoute(rute::class) == true }) {
                    NavigationBar {
                        tabUtama.forEach { (rute, label) ->
                            val dipilih = tujuan?.hasRoute(rute::class) == true
                            NavigationBarItem(
                                selected = dipilih,
                                onClick = {
                                    if (!dipilih) {
                                        navController.navigate(rute) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Text(label) }
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Daftar,
                modifier = Modifier.padding(padding).consumeWindowInsets(padding)
            ) {
                composable<Daftar> { entryDaftar ->
                    val peminjamanVm = viewModel(viewModelStoreOwner = entryDaftar) {
                        PeminjamanViewModel(sumberOffline)
                    }
                    LayarDaftarPeminjaman(
                        onTambahKlik = { navController.navigate(Form) },
                        onPeminjamanKlik = { id -> navController.navigate(Detail(id)) },
                        peminjamanViewModel = peminjamanVm,
                    )
                }
                composable<Beranda> { LayarBeranda() }
                composable<Profil> { LayarProfil() }
                composable<Detail> { entryDetail ->
                    val rute = entryDetail.toRoute<Detail>()
                    val detailViewModel = viewModel(viewModelStoreOwner = entryDetail) {
                        DetailPeminjamanViewModel(rute.id)
                    }
                    LayarDetailPeminjaman(detailViewModel, onKembali = { navController.popBackStack() })
                }
                composable<Form> { entryForm ->
                    val formViewModel = viewModel(viewModelStoreOwner = entryForm) {
                        FormPeminjamanViewModel(sumberOffline)
                    }
                    val asistenViewModel = viewModel(viewModelStoreOwner = entryForm) {
                        AsistenBukuViewModel(asistenBuku)
                    }
                    LayarFormPeminjaman(
                        viewModel = formViewModel,
                        asistenViewModel = asistenViewModel,
                        onKembali = { navController.popBackStack() },
                        onSimpanBerhasil = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
