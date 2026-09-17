package com.furkanusul.railmap

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform