package org.cmp.learning

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform