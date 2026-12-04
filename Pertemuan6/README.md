# Tugas Checkpoint Pertemuan 6 - Aplikasi Peminjaman Buku Perpustakaan

## Deskripsi Tema

Aplikasi ini berfokus pada sistem manajemen **Peminjaman Buku Perpustakaan** (Tema 17) yang dikembangkan menggunakan **Compose Multiplatform (Kotlin Multiplatform)**.

Pada Pertemuan 6, aplikasi dikembangkan lebih lanjut dengan mengintegrasikan layanan REST API menggunakan **MockAPI.io** dan **Ktor Client**. Integrasi ini bertujuan agar data peminjaman buku tidak hanya tersimpan pada penyimpanan lokal sementara (*Fake Data Source*), tetapi juga dapat diambil dan dikirim ke server melalui HTTP Request.

## Checklist Pemenuhan Checkpoint

1. **Integrasi REST API menggunakan Ktor Client:**
   - Menggunakan Ktor Client sebagai HTTP Client untuk berkomunikasi dengan layanan REST API.
   - Menggunakan plugin `ContentNegotiation` dan `kotlinx.serialization` untuk menangani format JSON.
   - Mengatur konfigurasi `HttpClient` serta alamat endpoint MockAPI.

2. **DTO dan Proses Konversi Data (Mapper):**
   - Membuat `PeminjamanDto` sebagai representasi data peminjaman yang diterima dan dikirim melalui API.
   - Menggunakan anotasi `@Serializable` agar data dapat dikonversi ke dan dari JSON.
   - Membuat `PeminjamanMapper` untuk mengubah data DTO menjadi model `Peminjaman` yang digunakan aplikasi.

3. **Repository dan Pengambilan Data (GET):**
   - Membuat `ApiService` untuk menangani HTTP Request ke endpoint MockAPI.
   - Membuat `PeminjamanRepository` sebagai penghubung antara API Service dan ViewModel.
   - Mengambil daftar peminjaman dari server menggunakan metode HTTP GET.
   - Menampilkan data hasil API pada `LayarDaftarPeminjaman` melalui `PeminjamanViewModel`.

4. **Penambahan Data (POST):**
   - Mengirim data peminjaman baru ke server menggunakan metode HTTP POST.
   - Mempertahankan validasi form melalui properti `bisaSimpan`.
   - Menampilkan status loading dan pesan error ketika proses penyimpanan berlangsung.
   - Memperbarui daftar peminjaman setelah data berhasil dikirim ke server.

## Konfigurasi API

Layanan REST API menggunakan MockAPI.io dengan endpoint berikut:

- **Platform:** MockAPI.io
- **Project:** perpustakaan
- **Resource:** Peminjaman
- **Base URL:** `https://6b12ac54346a7b14ea754ba0.mockapi.io/api/v1/Peminjaman`

Metode HTTP yang digunakan:

| Metode | Fungsi |
| :--- | :--- |
| GET | Mengambil seluruh data peminjaman dari server. |
| POST | Menambahkan data peminjaman baru ke server. |

## Struktur Berkas Utama (`shared`)

```text
Pertemuan6/shared/src/commonMain/kotlin/com/example/pertemuan6/
├── App.kt
├── model/
│   ├── Buku.kt
│   ├── Peminjaman.kt
│   └── StatusPeminjaman.kt
├── repository/
│   ├── PeminjamanDataSource.kt
│   └── FakePeminjamanDataSource.kt
├── data/
│   └── remote/
│       ├── PeminjamanDto.kt
│       ├── ApiService.kt
│       ├── PeminjamanRepository.kt
│       └── PeminjamanMapper.kt
├── ui/
│   ├── KolomTeks.kt
│   ├── DetailPeminjamanViewModel.kt
│   ├── FormPeminjamanUiState.kt
│   ├── FormPeminjamanViewModel.kt
│   ├── KartuPeminjaman.kt
│   ├── LayarDaftarPeminjaman.kt
│   ├── LayarDetailPeminjaman.kt
│   ├── LayarFormPeminjaman.kt
│   └── LayarTab.kt
└── viewmodel/
    └── PeminjamanViewModel.kt
```

## Tabel Pembagian Tugas

| Anggota | Berkas / Bagian Utama | Tanggung Jawab Utama |
| :--- | :--- | :--- |
| **Nafisya Ghalia (124140100)** | `PeminjamanDto.kt` dan konfigurasi MockAPI | Menyiapkan struktur DTO, menentukan properti data JSON, serta membuat dan mengatur resource Peminjaman pada MockAPI. |
| **Frichintia Niken G. N. (124140106)** | `ApiService.kt` dan konfigurasi Ktor | Mengatur dependency Ktor Client, konfigurasi HTTP Client, Content Negotiation, JSON Serialization, serta implementasi request GET dan POST. |
| **Olivia (124140034)** | `PeminjamanRepository.kt` dan `PeminjamanMapper.kt` | Membuat repository sebagai penghubung API dengan aplikasi serta mapper untuk mengonversi DTO menjadi model peminjaman. |
| **Fadilla Andia Putri (124140136)** | `PeminjamanViewModel.kt`, `FormPeminjamanViewModel.kt`, `LayarDaftarPeminjaman.kt`, dan `LayarFormPeminjaman.kt` | Menghubungkan API dengan tampilan aplikasi, mengelola proses pengambilan dan penambahan data, mempertahankan validasi form, serta menyusun dokumentasi proyek. |

## Cara Menjalankan Aplikasi & Pengujian

- **Android:** `./gradlew :androidApp:assembleDebug`
- **Desktop (JVM):** `./gradlew :desktopApp:run`
- **Unit Test (Shared JVM):** `./gradlew :shared:jvmTest`

Pengujian integrasi API dilakukan dengan langkah berikut:

1. Menjalankan aplikasi pada perangkat atau emulator Android.
2. Membuka halaman Daftar Peminjaman untuk menguji pengambilan data menggunakan GET.
3. Membuka Form Peminjaman dan mengisi data peminjaman baru.
4. Menekan tombol Simpan untuk menguji pengiriman data menggunakan POST.
5. Memeriksa data yang berhasil tersimpan melalui endpoint MockAPI.

## Tangkapan Layar Aplikasi

Tangkapan layar diambil dari aplikasi Compose Multiplatform yang berjalan pada Android.

| Daftar Peminjaman | Form Peminjaman |
| :---: | :---: |
| <img src="docs/screenshots/daftar.png" width="220" alt="Daftar peminjaman buku dari API"> | <img src="docs/screenshots/form.png" width="220" alt="Form tambah peminjaman buku"> |

|                                            Hasil Penambahan Data                                             |
|:------------------------------------------------------------------------------------------------------------:|
| <img src="docs/screenshots/hasil.png" width="220" alt="Daftar peminjaman setelah berhasil menambahkan data"> |
