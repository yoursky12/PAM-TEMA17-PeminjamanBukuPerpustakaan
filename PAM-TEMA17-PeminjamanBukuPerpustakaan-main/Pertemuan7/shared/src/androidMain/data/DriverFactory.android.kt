package com.example.pertemuan7.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.pertemuan7.db.PerpustakaanDb

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(PerpustakaanDb.Schema, context, "perpustakaan.db")
    }
}