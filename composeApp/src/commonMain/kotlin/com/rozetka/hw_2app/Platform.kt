package com.rozetka.hw_2app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform