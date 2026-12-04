// Simpan data baru (POST)
suspend fun simpanPeminjaman(peminjaman: com.example.pertemuan7.model.Peminjaman) {

    val entity = peminjaman.toEntity()

    db.perpustakaanQueries.simpanPeminjaman(
        id = entity.id,
        id_peminjaman = entity.id_peminjaman,
        nama_peminjam = entity.nama_peminjam,
        id_buku = entity.id_buku,
        judul_buku = entity.judul_buku,
        penulis = entity.penulis,
        penerbit = entity.penerbit,
        status = entity.status,
        denda = entity.denda,
        catatan = entity.catatan
    )

    try {
        api.tambahPeminjaman(peminjaman.toDto())
    } catch (e: Exception) {

        throw e
    }
}