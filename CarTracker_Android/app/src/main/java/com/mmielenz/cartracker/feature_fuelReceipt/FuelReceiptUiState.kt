package com.mmielenz.cartracker.feature_fuelReceipt

import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.toOffsetDateTime
import java.time.OffsetDateTime

data class FuelReceiptUiState(
    val car : String = "",

    val selectedDate: Long? = System.currentTimeMillis(),
    val offsetDateTime: OffsetDateTime = selectedDate.toOffsetDateTime(),
    val formatted: String = offsetDateTime.formatGerman(),

    val cost: Double = 0.0,
    val costInput: String = "",
    val costError : String? = null,

    val fuelAmount: Double = 0.0,
    val fuelAmountInput: String = "",
    val fuelAmountError : String? = null,

    val kilometers: Int = 0,
    val kilometersInput: String = "",
    val kilometersError : String? = null,

    val hasRefueledFully: Boolean = false,
)