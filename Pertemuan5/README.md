# Tugas Checkpoint Pertemuan 5 - Aplikasi Peminjaman Buku Perpustakaan

## Deskripsi Tema
Aplikasi ini berfokus pada sistem manajemen **Peminjaman Buku Perpustakaan** (Tema 17) yang dikembangkan menggunakan **Compose Multiplatform (Kotlin Multiplatform)**. Pada Pertemuan 5, struktur model, repository, dan tampilan daftar dari **Pertemuan 4** disamakan dan dilanjutkan untuk membangun fitur penambahan data peminjaman baru secara interaktif melalui layar form berbasis `UiState`, `ViewModel`, dan `StateFlow`.

## Checklist Pemenuhan Checkpoint
1. **Layar Form Entitas Utama (`LayarFormPeminjaman`) dengan Satu `KolomTeks` Tanpa State:**
   - Menggunakan satu composable reusable `KolomTeks` tanpa state internal (state hoisting penuh) untuk seluruh kolom input (`Nama Peminjam`, `Judul Buku`, `Pengarang`, `Penerbit`, dan `Catatan`).
   - Didesain modular (`onKembali`, `onSimpanBerhasil`) agar siap digunakan kembali sebagai tujuan navigasi pada pertemuan berikutnya.
2. **`UiState` dengan Properti `bisaSimpan` & `ViewModel` dengan `StateFlow`:**
   - `FormPeminjamanUiState` memiliki properti terhitung (`computed property`) `bisaSimpan` yang bernilai `true` hanya apabila seluruh kolom wajib telah terisi.
   - `FormPeminjamanViewModel` mengelola state form melalui `MutableStateFlow` / `StateFlow` dan hanya menyimpan data bila `bisaSimpan == true`.
3. **Penyimpanan Data & Pembaruan Layar Daftar Otomatis:**
   - `FakePeminjamanDataSource` mengelola daftar peminjaman menggunakan `StateFlow` sehingga data baru yang disimpan langsung masuk ke penyimpanan dan otomatis muncul pada urutan teratas `LayarDaftarPeminjaman`.

## Struktur Berkas Utama (`shared`)
```text
Pertemuan5/shared/src/commonMain/kotlin/com/example/pertemuan5/
├── App.kt
├── model/
│   ├── Buku.kt
│   ├── Peminjaman.kt
│   └── StatusPeminjaman.kt
├── repository/
│   ├── PeminjamanDataSource.kt
│   └── FakePeminjamanDataSource.kt
└── ui/
    ├── KolomTeks.kt
    ├── FormPeminjamanUiState.kt
    ├── FormPeminjamanViewModel.kt
    ├── KartuPeminjaman.kt
    ├── LayarDaftarPeminjaman.kt
    └── LayarFormPeminjaman.kt
```

## Tabel Pembagian Tugas

| Anggota | Berkas Utama | Tanggung Jawab Utama |
| :--- | :--- | :--- |
| **Nafisya Ghalia (124140100)** | `FakePeminjamanDataSource.kt` & `PeminjamanDataSource.kt` | Mengubah penyimpanan daftar peminjaman ke `StateFlow` serta menambahkan fungsi tambah data & generator ID otomatis. |
| **Frichintia Niken G. N. (124140106)** | `KolomTeks.kt` & `FormPeminjamanUiState.kt` | Membuat komponen input teks tanpa state (`KolomTeks`) serta `FormPeminjamanUiState` dengan properti terhitung `bisaSimpan`. |
| **Olivia (124140034)** | `FormPeminjamanViewModel.kt` & `LayarFormPeminjaman.kt` | Menyusun `ViewModel` berbasis `StateFlow` dengan validasi simpan serta membangun antarmuka layar form peminjaman. |
| **Fadilla Andia Putri (124140136)** | `LayarDaftarPeminjaman.kt`, `KartuPeminjaman.kt`, `App.kt`, & `README.md` | Menghubungkan tombol tambah ke layar form, menampilkan pembaruan daftar otomatis, serta menyusun dokumentasi proyek. |

## Cara Menjalankan Aplikasi & Pengujian
- **Android:** `./gradlew :androidApp:assembleDebug`
- **Desktop (JVM):** `./gradlew :desktopApp:run`
- **Unit Test (Shared JVM):** `./gradlew :shared:jvmTest`

## Tangkapan Layar Aplikasi

> Silakan tambahkan tangkapan layar terbaru setelah menjalankan aplikasi pada emulator Android atau Desktop:

- **Layar Daftar Peminjaman (Awal):**
  `<!-- Tambahkan tangkapan layar daftar awal di sini -->`
- **Layar Form Tambah Peminjaman (Tombol Simpan Nonaktif / Aktif):**
  `<!-- Tambahkan tangkapan layar layar form di sini -->`
- **Layar Daftar Setelah Data Baru Ditambahkan:**
  `<!-- Tambahkan tangkapan layar daftar setelah data baru tersimpan di sini -->`
