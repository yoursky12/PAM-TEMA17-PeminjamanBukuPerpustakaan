# Checkpoint Kelompok Minggu 7 — Tema 17 (Peminjaman Buku Perpustakaan)

Implementasi penyimpanan lokal offline-first menggunakan **SQLDelight 2.0.2**:

1. **Skema `.sq` Entitas Utama & Draf**:
   - `shared/src/commonMain/sqldelight/com/example/pertemuan7/db/Peminjaman.sq`: query `semua`, `byId`, `simpan`, dan `hapusSemua`.
   - `shared/src/commonMain/sqldelight/com/example/pertemuan7/db/Draf.sq`: query `ambil`, `simpan`, dan `hapus`.
2. **`expect` / `actual DriverFactory`**:
   - `commonMain`: `DriverFactory.kt`
   - `androidMain`: `DriverFactory.android.kt` (`AndroidSqliteDriver`)
   - `jvmMain`: `DriverFactory.jvm.kt` (`JdbcSqliteDriver`)
   - `iosMain`: `DriverFactory.ios.kt` (`NativeSqliteDriver`)
3. **Sumber Offline (`SumberPeminjamanOffline.kt`)**:
   - `pantauSemua()` mengamati tabel `PeminjamanEntity` secara reaktif via `asFlow().mapToList`.
   - `segarkan()` mengambil data jaringan dari `ApiService.getPeminjaman()` lalu menulis ke SQLite di dalam `db.transaction`.
4. **Draf Form Otomatis (`FormPeminjamanViewModel.kt`)**:
   - Setiap perubahan kolom form otomatis tersimpan ke `DrafEntity`, dimuat kembali saat form dibuka ulang, dan dihapus setelah pengajuan berhasil disimpan.
