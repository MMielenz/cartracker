package com.mmielenz.cartracker.core.models

import java.util.UUID

enum class FuelType{
    PETROL, DIESEL
}

data class Car(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val fuelType: FuelType,
) {
    override fun toString(): String {
        return name
    }
}
