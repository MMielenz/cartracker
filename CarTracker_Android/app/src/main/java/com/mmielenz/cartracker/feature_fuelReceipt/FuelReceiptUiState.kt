package com.mmielenz.cartracker.feature_fuelReceipt

import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.formatIso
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

    val dataEntrys: List<Receipt> = listOf()
)