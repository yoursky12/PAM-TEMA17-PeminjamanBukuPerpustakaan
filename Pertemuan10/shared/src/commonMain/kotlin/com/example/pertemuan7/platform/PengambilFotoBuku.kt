package com.example.pertemuan7.platform

import androidx.compose.runtime.Composable

interface PengambilFotoBuku {
    suspend fun ambilFoto(): ByteArray?
    fun bukaPengaturan()
}

class PengambilFotoBukuPalsu(
    var izinDiberikan: Boolean = true,
    var fotoContoh: ByteArray = byteArrayOf(1, 2, 3, 4),
) : PengambilFotoBuku {
    var pengaturanDibuka: Boolean = false

    override suspend fun ambilFoto(): ByteArray? =
        if (izinDiberikan) fotoContoh else null

    override fun bukaPengaturan() {
        pengaturanDibuka = true
    }
}

@Composable
expect fun TombolFotoBuktiBuku(onFoto: (ByteArray?) -> Unit)
