package com.mmielenz.cartracker.core.network

import com.mmielenz.cartracker.core.models.UserCredentials
import com.mmielenz.cartracker.core.models.Jwt
import com.mmielenz.cartracker.core.models.Receipt
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("fuelReceipt/getAll")
    suspend fun getReceipts(): ApiResponseList<Receipt>

    @POST("fuelReceipt/add")
    suspend fun postReceipt(@Body receipt: Receipt): ApiResponseObject<Receipt>


    @POST("auth/register")
    suspend fun register(@Body userCredentials: UserCredentials): ApiResponseObject<Unit>

    @POST("auth/login")
    suspend fun login(@Body userCredentials: UserCredentials): ApiResponseObject<Jwt>
}