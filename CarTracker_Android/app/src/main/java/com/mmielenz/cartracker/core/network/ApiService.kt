package com.mmielenz.cartracker.core.network

import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.models.TankResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("fuelReceipt/getAll")
    suspend fun getReceipts(): TankResponse
}