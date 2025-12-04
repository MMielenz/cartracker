package com.mmielenz.cartracker.core.network

data class ApiResponseList<T>(
    val success: Boolean,
    val message: String,
    val data: List<T>
)

data class ApiResponseObject<T>(
    val success: Boolean,
    val message: String,
    val data: T
)

data class ApiResponseEmpty(
    val success: Boolean,
    val message: String,
    val data: Unit
)