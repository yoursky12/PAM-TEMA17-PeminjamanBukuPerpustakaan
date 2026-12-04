package com.example.pertemuan6

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
