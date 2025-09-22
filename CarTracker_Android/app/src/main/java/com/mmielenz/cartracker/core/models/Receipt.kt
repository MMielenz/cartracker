package com.mmielenz.cartracker.core.models


data class TankResponse(
    val success: Boolean,
    val message: String,
    val data: List<Receipt>
)


data class Receipt(
    val car : String,
    val date: String,
    val cost: String,
    val fuelAmount: String
)
