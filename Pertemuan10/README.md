# Checkpoint Kelompok Minggu 10 — Tema 17 (Peminjaman Buku Perpustakaan — Koin DI, 10 Unit Test, 3 UI Test)

Implementasi **Checkpoint Kelompok Minggu 10**:

1. **Koin Dependency Injection Terpasang**:
   - `di/ModulAplikasi.kt`: `buatDataModule` / `dataModule` dan `uiModule`.
   - `App.kt`: membungkus aplikasi dengan `KoinApplication`.
   - Seluruh layar (`LayarDaftarPeminjaman`, `LayarFormPeminjaman`, `LayarAsistenBuku`, dan `DetailPeminjamanViewModel`) mengambil ViewModel melalui `koinViewModel()`.
   - Terverifikasi lewat `ModulAplikasiTest` (`KoinTest` + `modulUjiBuku` + `stopKoin()` di `@AfterTest`).

2. **10 Unit Test UiState & ViewModel dengan Fake (Tanpa Jaringan & Tanpa API Key)**:
   - `FormPeminjamanViewModelTest` (7 test): UiState kosong, nama spasi, judul spasi, valid lengkap, ubah kolom, simpan ditolak jika tidak valid, dan reset form.
   - `AsistenBukuViewModelTest` (3 test): awal `Kosong`, berhasil `Saran` (`AsistenBukuPalsu`), dan gagal `Gagal` (`AsistenBukuGagal`).

3. **3 UI Test dengan `runComposeUiTest` (Form, Daftar, dan Layar AI)**:
   - `LayarPerpustakaanUiTest`:
     1. `ujiLayarFormTombolSimpanAktifSetelahWajibDiisi` (`LayarFormPeminjaman`)
     2. `ujiLayarDaftarMenampilkanJudulDanTombolTambah` (`LayarDaftarPeminjaman`)
     3. `ujiLayarAiTombolMintaSaranAktifSetelahDeskripsiDiisi` (`LayarAsistenBuku`)

## Cara Menjalankan Semua Pengujian (Lulus di Laptop Semua Anggota)

```powershell
.\gradlew.bat :shared:jvmTest :androidApp:compileDebugKotlin
```
