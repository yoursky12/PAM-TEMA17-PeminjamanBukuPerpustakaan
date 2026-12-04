package com.example.pertemuan7.platform

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun TombolFotoBuktiBuku(onFoto: (ByteArray?) -> Unit) {
    Button(
        onClick = { onFoto(null) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text("Ambil Foto Bukti Buku")
    }
}
