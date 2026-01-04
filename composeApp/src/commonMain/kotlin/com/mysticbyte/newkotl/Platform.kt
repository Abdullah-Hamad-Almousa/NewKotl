package com.mysticbyte.newkotl

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform