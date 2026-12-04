package com.example.pertemuan7.platform

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun TombolFotoBuktiBuku(onFoto: (ByteArray?) -> Unit) {
    Button(
        onClick = {
            val dialog = FileDialog(null as Frame?, "Pilih foto bukti buku", FileDialog.LOAD)
            dialog.isVisible = true
            val berkas = dialog.file?.let { File(dialog.directory, it) }
            onFoto(berkas?.readBytes())
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text("Pilih Foto Bukti Buku (Desktop)")
    }
}
