package com.mmielenz.cartracker.core.models

import java.time.OffsetDateTime
import java.util.UUID


data class Receipt(
    val id: UUID = UUID.randomUUID(),
    val car: String,
    val date: OffsetDateTime,
    val cost: Double,
    val fuelAmount: Double,
    val kilometerReading: Int,
    val hasRefueledFully: Boolean
)