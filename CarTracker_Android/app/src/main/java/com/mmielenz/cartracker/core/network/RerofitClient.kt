package com.mmielenz.cartracker.core.network

import android.content.Context
import com.google.gson.GsonBuilder
import com.mmielenz.cartracker.core.data.AuthInterceptor
import com.mmielenz.cartracker.core.data.AuthManager
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.time.OffsetDateTime


object RetrofitClient {
    private lateinit var authManager: AuthManager

    // Initialisierung mit Context, um AuthManager zu instanziieren
    fun init(context: Context) {
        authManager = AuthManager(context)
    }


    val apiService: ApiService by lazy {
        require(::authManager.isInitialized) {
            "RetrofitClient must be initialized with context before usage. Call RetrofitClient.init(context) first."
        }

        val gson = GsonBuilder()
            .registerTypeAdapter(OffsetDateTime::class.java, OffsetDateTimeAdapter())
            .create()

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor { authManager.getToken() })
            .build()

        Retrofit.Builder()
            .baseUrl("https://10.0.146.53:3001/carTracker/") // Wichtig: mit abschließendem '/'
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(okHttpClient)
            .build()
            .create(ApiService::class.java)
    }
}
