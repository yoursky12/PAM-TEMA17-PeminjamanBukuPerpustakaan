package com.example.pertemuan5

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
