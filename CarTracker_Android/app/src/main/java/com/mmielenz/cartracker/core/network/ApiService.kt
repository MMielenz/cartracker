package com.mmielenz.cartracker.core.network

import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.Jwt
import com.mmielenz.cartracker.core.models.OneTimeUserCredentials
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.models.UserCredentials
import com.mmielenz.cartracker.core.models.UserEMail
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST

interface ApiService {
    @GET("fuelReceipt/getAll")
    suspend fun getReceipts(): Response<ApiResponseList<Receipt>>

    @POST("fuelReceipt/add")
    suspend fun postReceipt(@Body receipt: Receipt): Response<ApiResponseObject<Receipt>>

    @GET("car/getAll")
    suspend fun getCars(): Response<ApiResponseList<Car>>

    @POST("car/add")
    suspend fun postCar(@Body car: Car): Response<ApiResponseObject<Car>>


    @POST("auth/register")
    suspend fun register(@Body userCredentials: UserCredentials): Response<ApiResponseObject<Jwt>>

    @POST("auth/login")
    suspend fun login(@Body userCredentials: UserCredentials): Response<ApiResponseObject<Jwt>>

    @POST("auth/createOneTimeLogin")
    suspend fun createOneTimeLogin(@Body userEMail: UserEMail): Response<ApiResponseEmpty>

    @POST("auth/oneTimeLogin")
    suspend fun oneTimeLogin(@Body credentials: OneTimeUserCredentials): Response<ApiResponseObject<Jwt>>

    @PATCH("auth/setNewPassword")
    suspend fun setNewPassword(
        @Header("Authorization") token: String,
        @Body userCredentials: UserCredentials
    ): Response<ApiResponseObject<Jwt>>
}