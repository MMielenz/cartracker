package com.mmielenz.cartracker.core.network

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: List<T>
)
