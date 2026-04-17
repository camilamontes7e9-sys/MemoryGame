package org.memory.game

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform