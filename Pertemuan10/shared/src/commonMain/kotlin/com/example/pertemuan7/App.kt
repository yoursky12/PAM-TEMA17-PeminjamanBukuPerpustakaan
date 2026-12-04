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
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.pertemuan7.data.DriverFactory
import com.example.pertemuan7.di.buatDataModule
import com.example.pertemuan7.di.uiModule
import com.example.pertemuan7.ui.DetailPeminjamanViewModel
import com.example.pertemuan7.ui.LayarAsistenBuku
import com.example.pertemuan7.ui.LayarDaftarPeminjaman
import com.example.pertemuan7.ui.LayarDetailPeminjaman
import com.example.pertemuan7.ui.LayarFormPeminjaman
import com.example.pertemuan7.ui.LayarProfil
import kotlinx.serialization.Serializable
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Serializable
internal data object Daftar

@Serializable
internal data object Asisten

@Serializable
internal data object Profil

@Serializable
internal data class Detail(val id: String)

@Serializable
internal data object Form

private val tabUtama = listOf(Daftar to "Daftar", Asisten to "Asisten AI", Profil to "Profil")

@Composable
fun App(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) {
    KoinApplication(application = {
        modules(
            buatDataModule(driverFactory = driverFactory, geminiApiKey = geminiApiKey),
            uiModule,
        )
    }) {
        MaterialTheme {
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
                                    icon = { Text(label) },
                                )
                            }
                        }
                    }
                },
            ) { padding ->
                NavHost(
                    navController = navController,
                    startDestination = Daftar,
                    modifier = Modifier.padding(padding).consumeWindowInsets(padding),
                ) {
                    composable<Daftar> {
                        LayarDaftarPeminjaman(
                            onTambahKlik = { navController.navigate(Form) },
                            onPeminjamanKlik = { id -> navController.navigate(Detail(id)) },
                        )
                    }
                    composable<Asisten> { LayarAsistenBuku() }
                    composable<Profil> { LayarProfil() }
                    composable<Detail> { entryDetail ->
                        val rute = entryDetail.toRoute<Detail>()
                        val detailViewModel: DetailPeminjamanViewModel =
                            koinViewModel(key = "detail_${rute.id}") { parametersOf(rute.id) }
                        LayarDetailPeminjaman(
                            viewModel = detailViewModel,
                            onKembali = { navController.popBackStack() },
                        )
                    }
                    composable<Form> {
                        LayarFormPeminjaman(
                            onKembali = { navController.popBackStack() },
                            onSimpanBerhasil = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
