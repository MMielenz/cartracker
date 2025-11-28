package com.mmielenz.cartracker.feature_graphs

import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.FuelType
import com.mmielenz.cartracker.core.models.Receipt
import java.util.UUID

val defaultCar = Car(UUID(0L, 0L), "Alle Autos", fuelType = FuelType.PETROL)


data class GraphsUiState(
    val isLoading: Boolean = true,

    val car: Car = defaultCar,
    val cars: List<Car> = listOf(defaultCar),
    val receipts: List<Receipt> = listOf(),
    val filteredReceipts: List<Receipt> = listOf()
)