package com.mmielenz.cartracker.core.models

import java.time.OffsetDateTime
import java.util.UUID


data class Receipt(
    val id: UUID = UUID.randomUUID(),
    val date: OffsetDateTime,
    val cost: Double,
    val fuelAmount: Double,
    val kilometerReading: Int,
    val hasRefueledFully: Boolean,
    val carId: UUID?,
    val Car: Car?
)