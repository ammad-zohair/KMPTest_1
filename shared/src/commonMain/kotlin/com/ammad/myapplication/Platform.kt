package com.ammad.myapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform