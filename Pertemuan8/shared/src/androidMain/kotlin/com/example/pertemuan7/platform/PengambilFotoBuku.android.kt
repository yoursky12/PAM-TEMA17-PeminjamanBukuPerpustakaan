package com.example.pertemuan7.platform

import android.Manifest
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.ByteArrayOutputStream

@Composable
actual fun TombolFotoBuktiBuku(onFoto: (ByteArray?) -> Unit) {
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        val bytes = bitmap?.let { b ->
            val keluar = ByteArrayOutputStream()
            b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
            keluar.toByteArray()
        }
        onFoto(bytes)
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        if (boleh) kamera.launch(null) else onFoto(null)
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = { izin.launch(Manifest.permission.CAMERA) },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Ambil Foto Bukti Buku")
        }

        if (ditolak) {
            Text(
                text = "Izin kamera ditolak. Tanpa foto bukti, peminjaman tetap bisa dikirim.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
            OutlinedButton(
                onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null),
                    )
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Buka Pengaturan")
            }
        }
    }
}
