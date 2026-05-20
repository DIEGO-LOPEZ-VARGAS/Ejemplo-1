package com.example.inicio

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform