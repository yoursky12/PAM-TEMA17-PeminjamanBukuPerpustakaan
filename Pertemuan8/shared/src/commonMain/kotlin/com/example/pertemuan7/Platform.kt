package com.example.pertemuan7

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
