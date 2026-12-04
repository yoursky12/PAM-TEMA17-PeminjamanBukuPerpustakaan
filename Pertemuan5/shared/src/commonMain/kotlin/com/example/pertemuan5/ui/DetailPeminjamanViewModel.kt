package com.example.pertemuan5.ui

import androidx.lifecycle.ViewModel
import com.example.pertemuan5.repository.FakePeminjamanDataSource
import com.example.pertemuan5.repository.PeminjamanDataSource
import kotlinx.coroutines.flow.map

class DetailPeminjamanViewModel(
    id: String,
    dataSource: PeminjamanDataSource = FakePeminjamanDataSource
) : ViewModel() {
    private val daftar = dataSource.daftarPeminjaman
    val dataAwal = daftar.value.firstOrNull { it.idPeminjaman == id }
    val peminjaman = daftar.map { data -> data.firstOrNull { it.idPeminjaman == id } }
}
