package com.example.pertemuan6.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Komponen input teks tanpa state (stateless).
 * Seluruh nilai dan perubahan state dikendalikan oleh pemanggil (state hoisting).
 */
@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onNilaiBerubah: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    singleLine: Boolean = true,
    isError: Boolean = false,
    pesanPendukung: String? = null
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiBerubah,
        label = { Text(label) },
        placeholder = if (placeholder.isNotEmpty()) {
            { Text(placeholder) }
        } else {
            null
        },
        singleLine = singleLine,
        isError = isError,
        supportingText = if (!pesanPendukung.isNullOrBlank()) {
            { Text(pesanPendukung) }
        } else {
            null
        },
        modifier = modifier.fillMaxWidth()
    )
}
