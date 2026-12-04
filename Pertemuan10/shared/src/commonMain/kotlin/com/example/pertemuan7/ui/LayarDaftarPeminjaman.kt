package com.example.pertemuan7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pertemuan7.viewmodel.PeminjamanViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LayarDaftarPeminjaman(
    onTambahKlik: () -> Unit,
    onPeminjamanKlik: (String) -> Unit,
    peminjamanViewModel: PeminjamanViewModel = koinViewModel(),
) {
    val dataList by peminjamanViewModel.daftarPeminjaman.collectAsState()

    androidx.compose.runtime.LaunchedEffect(Unit) {
        peminjamanViewModel.ambilDataPeminjaman()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Peminjaman Buku") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambahKlik) {
                Icon(
                    imageVector = IkonTambah,
                    contentDescription = "Tambah Peminjaman"
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(
                items = dataList,
                key = { it.idPeminjaman }
            ) { item ->
                KartuPeminjaman(
                    item = item,
                    onKlik = { onPeminjamanKlik(item.idPeminjaman) }
                )
            }
        }
    }
}

private val IkonTambah: ImageVector by lazy {
    ImageVector.Builder(
        name = "Tambah",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(fill = SolidColor(Color.Black)) {
            moveTo(19f, 13f)
            horizontalLineTo(13f)
            verticalLineTo(19f)
            horizontalLineTo(11f)
            verticalLineTo(13f)
            horizontalLineTo(5f)
            verticalLineTo(11f)
            horizontalLineTo(11f)
            verticalLineTo(5f)
            horizontalLineTo(13f)
            verticalLineTo(11f)
            horizontalLineTo(19f)
            close()
        }
    }.build()
}
