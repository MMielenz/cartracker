package com.mmielenz.cartracker.feature_settings

import com.mmielenz.cartracker.core.models.Car

data class SettingsUiState(
    val isLoading: Boolean = false,

    val email: String = "",

    val currentCars: List<Car> = listOf(),

    val isAddingCar: Boolean = false,
    val carName: String = "",
    val carNameError: String? = null,
    val fuelTypes: List<String> = listOf("Benzin", "Diesel"),
    val fuelType: String = fuelTypes[0],
)