package com.example.pertemuan6.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pertemuan6.model.Peminjaman
import com.example.pertemuan6.model.StatusPeminjaman

@Composable
fun LabelStatus(status: StatusPeminjaman) {
    val (bgColor, textColor) = when (status) {
        is StatusPeminjaman.Diajukan -> Color(0xFFFFF3CD) to Color(0xFF856404)
        is StatusPeminjaman.Dipinjam -> Color(0xFFCCE5FF) to Color(0xFF004085)
        is StatusPeminjaman.Dikembalikan -> Color(0xFFD4EDDA) to Color(0xFF155724)
    }

    Box(
        modifier = Modifier
            .background(bgColor, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = status.label,
            color = textColor,
            fontSize = 12.sp
        )
    }
}

@Composable
fun KartuPeminjaman(item: Peminjaman, onKlik: () -> Unit) {
    Card(
        onClick = onKlik,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = item.idPeminjaman, style = MaterialTheme.typography.titleSmall)
                LabelStatus(status = item.status)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = item.buku.judul, style = MaterialTheme.typography.titleLarge)
            Text(
                text = "${item.buku.pengarang} • ${item.buku.penerbit}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Peminjam: ${item.namaPeminjam}",
                style = MaterialTheme.typography.bodyMedium
            )
            if (!item.catatan.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Catatan: ${item.catatan}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (item.denda != null && item.denda > 0.0) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Denda: Rp ${item.denda.toInt()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
