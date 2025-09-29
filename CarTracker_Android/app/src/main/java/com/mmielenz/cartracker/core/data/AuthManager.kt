package com.mmielenz.cartracker.core.data

import android.content.Context
import androidx.core.content.edit

class AuthManager(context: Context) {
    private val sharedPrefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        sharedPrefs.edit { putString("jwt_token", token) }
    }

    fun getToken(): String? {
        return sharedPrefs.getString("jwt_token", null)
    }

    fun clearToken() {
        sharedPrefs.edit { remove("jwt_token") }
    }
}
