package com.example.pertemuan7.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object ApiService {

    const val BASE_URL =
        "https://6b12ac54346a7b14ea754ba0.mockapi.io/api/v1/Peminjaman"

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    explicitNulls = false
                }
            )
        }
    }

    // GET: mengambil semua data peminjaman
    suspend fun getPeminjaman(): List<PeminjamanDto> {
        return client.get(BASE_URL).body()
    }

    // POST: menambahkan data peminjaman
    suspend fun tambahPeminjaman(
        data: PeminjamanDto
    ): PeminjamanDto {
        return client.post(BASE_URL) {
            contentType(ContentType.Application.Json)
            setBody(data)
        }.body()
    }
}
