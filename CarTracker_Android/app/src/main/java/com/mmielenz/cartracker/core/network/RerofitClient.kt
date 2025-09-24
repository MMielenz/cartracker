package com.mmielenz.cartracker.core.network

import com.google.gson.GsonBuilder
import com.mmielenz.cartracker.core.network.OffsetDateTimeAdapter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.time.OffsetDateTime

object RetrofitClient {
    val apiService: ApiService by lazy {
        val gson = GsonBuilder()
            .registerTypeAdapter(OffsetDateTime::class.java, OffsetDateTimeAdapter())
            .create()


        Retrofit.Builder()
            .baseUrl("http://10.0.146.53:3001/carTracker/") // Wichtig: mit abschließendem '/'
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService::class.java)
    }
}