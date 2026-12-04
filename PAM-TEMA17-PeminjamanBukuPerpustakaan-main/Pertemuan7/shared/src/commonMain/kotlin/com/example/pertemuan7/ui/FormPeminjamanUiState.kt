package com.example.pertemuan7.ui

import com.example.pertemuan7.model.StatusPeminjaman

data class FormPeminjamanUiState(
    val namaPeminjam: String = "",
    val judulBuku: String = "",
    val pengarang: String = "",
    val penerbit: String = "",
    val catatan: String = "",
    val status: StatusPeminjaman = StatusPeminjaman.Diajukan
) {
    /**
     * Properti yang dihitung (computed property) untuk menentukan
     * apakah seluruh kolom wajib sudah terisi dengan valid.
     */
    val bisaSimpan: Boolean
        get() = namaPeminjam.isNotBlank() &&
            judulBuku.isNotBlank() &&
            pengarang.isNotBlank() &&
            penerbit.isNotBlank()
}
