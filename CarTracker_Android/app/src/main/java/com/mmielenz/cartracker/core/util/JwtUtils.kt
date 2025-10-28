package com.mmielenz.cartracker.core.util

import android.util.Log
import org.json.JSONObject
import java.util.Base64


object JwtUtils {
    fun getEmailFromToken(token: String?): String? {
        return try {
            if (token == null) return null
            val parts = token.split(".")
            if (parts.size < 2) return null

            val payload = parts[1]
            val decoder = Base64.getUrlDecoder()
            val decodedBytes = decoder.decode(payload)
            val json = JSONObject(String(decodedBytes))

            json.getString("email")
        } catch (e: Exception) {
            e.message?.let { Log.d("jwtUtils", it) }
            null
        }
    }

    fun hasValidToken(token: String?): Boolean {
        return try {
            if (token == null) return false
            val parts = token.split(".")
            if (parts.size < 2) return false

            val payload = parts[1]
            val decoder = Base64.getUrlDecoder()
            val decodedBytes = decoder.decode(payload)
            val json = JSONObject(String(decodedBytes))

            val exp = json.optLong("exp", 0L)
            if (exp == 0L) return false // Kein Ablaufdatum -> ungültig

            val currentTime = System.currentTimeMillis() / 1000 // Sekunden
            exp > currentTime
        } catch (e: Exception) {
            e.message?.let { Log.d("jwtUtils", it) }
            false
        }
    }
}