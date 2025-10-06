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
}