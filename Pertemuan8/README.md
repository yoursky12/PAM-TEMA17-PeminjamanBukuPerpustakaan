# Checkpoint Kelompok Minggu 8 — Tema 17 (Peminjaman Buku Perpustakaan)

Implementasi fitur platform **Kamera untuk Foto Bukti Kondisi Buku** pada aplikasi **Peminjaman Buku Perpustakaan**:

1. **Interface, Versi Palsu, dan `expect`/`actual`**:
   - `platform/PengambilFotoBuku.kt`: `interface PengambilFotoBuku`, versi palsu `PengambilFotoBukuPalsu` (diuji di `PengambilFotoBukuPalsuTest.kt`), dan `@Composable expect fun TombolFotoBuktiBuku(onFoto: (ByteArray?) -> Unit)`.
2. **Berjalan Multiplatform (Android, Desktop/JVM, iOS)**:
   - **Android** (`PengambilFotoBuku.android.kt` + `AndroidManifest.xml`): izin `CAMERA` diminta hanya saat tombol **Ambil Foto Bukti Buku** ditekan (`RequestPermission`), mengambil foto lewat `TakePicturePreview()` lalu kompres JPEG 85.
   - **Desktop (JVM)** (`PengambilFotoBuku.jvm.kt`): membuka `FileDialog` AWT untuk memilih berkas gambar tanpa izin kamera runtime.
   - **iOS** (`PengambilFotoBuku.ios.kt` + `Info.plist`): menambahkan `NSCameraUsageDescription`.
3. **Tetap Berjalan Saat Izin Ditolak**:
   - Jika izin kamera ditolak (sekali atau permanen), muncul pesan bahwa peminjaman tetap dapat disimpan tanpa foto serta tombol **Buka Pengaturan** (`Settings.ACTION_APPLICATION_DETAILS_SETTINGS`).

## Dokumentasi Klip Izin Diberikan & Ditolak

> Simpan klip/rekaman layar atau screenshot ke folder `docs/` lalu sesuaikan tautan berikut:

- **Izin Kamera Diberikan:** `![Izin Diberikan](docs/izin_diberikan.gif)`
- **Izin Kamera Ditolak (Tetap Bisa Simpan + Tombol Buka Pengaturan):** `![Izin Ditolak](docs/izin_ditolak.gif)`
