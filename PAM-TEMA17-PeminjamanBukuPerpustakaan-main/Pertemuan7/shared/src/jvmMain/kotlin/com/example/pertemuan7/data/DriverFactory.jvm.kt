package com.example.pertemuan7.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.JdbcSqliteDriver
import com.example.pertemuan7.db.PerpustakaanDb

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {

        return JdbcSqliteDriver("jdbc:sqlite:perpustakaan.db", schema = PerpustakaanDb.Schema)
    }
}