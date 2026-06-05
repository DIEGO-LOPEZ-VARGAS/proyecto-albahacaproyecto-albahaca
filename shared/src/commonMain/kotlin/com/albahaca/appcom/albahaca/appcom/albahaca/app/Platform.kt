package com.albahaca.appcom.albahaca.appcom.albahaca.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform