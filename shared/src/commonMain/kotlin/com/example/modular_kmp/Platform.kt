package com.example.modular_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform