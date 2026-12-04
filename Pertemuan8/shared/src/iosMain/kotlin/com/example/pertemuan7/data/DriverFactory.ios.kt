package com.example.pertemuan7.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.pertemuan7.db.PerpustakaanDb

actual class DriverFactory {
    actual fun createDriver(): SqlDriver =
        NativeSqliteDriver(PerpustakaanDb.Schema, "perpustakaan.db")
}
