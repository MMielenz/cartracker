package com.mmielenz.cartracker.core.network

import com.mmielenz.cartracker.core.models.Receipt
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("fuelReceipt/getAll")
    suspend fun getReceipts(): ApiResponseList<Receipt>

    @POST("fuelReceipt/add")
    suspend fun postReceipt(@Body receipt: Receipt): ApiResponseObject<Receipt>
}