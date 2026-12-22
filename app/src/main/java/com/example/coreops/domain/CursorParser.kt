package com.example.coreops.domain

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

/**
 * Утиліта для витягування параметра пагінації (cursor) з URL наступної сторінки.
 * Не залежить від Android SDK, тому стабільно працює у локальних JVM-тестах.
 */
object CursorParser {

    /**
     * Парсить переданий URL засобами OkHttp та повертає декодоване значення параметра cursor.
     */
    fun extractCursor(url: String?): String? {
        if (url.isNullOrBlank()) return null
        return url.toHttpUrlOrNull()?.queryParameter("cursor")
    }
}
