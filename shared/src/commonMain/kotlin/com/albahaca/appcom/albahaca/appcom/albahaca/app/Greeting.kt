package com.albahaca.appcom.albahaca.appcom.albahaca.app

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}