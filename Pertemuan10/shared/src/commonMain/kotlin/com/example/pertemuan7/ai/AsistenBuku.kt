package com.example.pertemuan7.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
const val GEMINI_MODEL = "gemini-4-hydrogen"
const val URL_GEMINI = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

fun buatClientGemini() = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }
    expectSuccess = true
}

interface AsistenBuku {
    suspend fun sarankan(deskripsiKebutuhan: String): Result<SaranBuku>
}

class AsistenBukuPalsu : AsistenBuku {
    override suspend fun sarankan(deskripsiKebutuhan: String): Result<SaranBuku> {
        delay(800)
        return Result.success(
            SaranBuku(
                kategori = "Pemrograman",
                lokasiRak = "Rak A - Informatika",
                durasi = "14 Hari",
                alasan = "Buku teks pemrograman dapat dipinjam 14 hari dari Rak A.",
            )
        )
    }
}

class AsistenBukuGagal(
    private val pesan: String = "Koneksi ke layanan AI gagal",
) : AsistenBuku {
    override suspend fun sarankan(deskripsiKebutuhan: String): Result<SaranBuku> {
        delay(400)
        return Result.failure(RuntimeException(pesan))
    }
}

class AsistenGeminiBuku(
    private val client: HttpClient,
    private val kunci: String,
) : AsistenBuku {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(deskripsiKebutuhan: String): Result<SaranBuku> = try {
        if (kunci.isBlank()) error("GEMINI_API_KEY belum diatur di local.properties")

        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaanBuku(susunPromptPeminjamanBuku(deskripsiKebutuhan)))
        }.body()

        val teks = jawab.candidates
            ?.firstOrNull()
            ?.content
            ?.parts
            ?.firstOrNull()
            ?.text
            ?: error("Gemini tidak memberi jawaban")

        Result.success(json.decodeFromString<SaranBuku>(teks))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
