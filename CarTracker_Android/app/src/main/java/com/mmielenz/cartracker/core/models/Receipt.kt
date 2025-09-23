package com.mmielenz.cartracker.core.models

import java.time.OffsetDateTime


data class Receipt(
    val car: String,
    val date: OffsetDateTime,
    val cost: Double,
    val fuelAmount: Double
)