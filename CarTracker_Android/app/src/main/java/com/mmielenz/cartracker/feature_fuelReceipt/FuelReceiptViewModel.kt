package com.mmielenz.cartracker.feature_fuelReceipt


import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.toDoubleLocale
import com.mmielenz.cartracker.core.util.toOffsetDateTime
import com.mmielenz.cartracker.core.util.toStringLocale
import kotlinx.coroutines.launch

class FuelReceiptViewModel : ViewModel() {
    var uiState = mutableStateOf(FuelReceiptUiState())
        private set

    private val numberRegex = Regex("^\\d+(?:[.,]\\d{1,2})?$")

    private fun setDateUiState(newDate: Long?) {
        val offsetDateTime = newDate.toOffsetDateTime()
        val formatted = offsetDateTime.formatGerman()
        uiState.value = uiState.value.copy(
            selectedDate = newDate,
            offsetDateTime = offsetDateTime,
            formatted = formatted
        )
    }

    private fun postFuelReceipt(receipt: Receipt) {
        Log.d("Api", "Start Post Fuel Receipt")
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.postReceipt(receipt)
                ApiLog("" + response.body()?.success)
            } catch (e: Exception) {
                ApiLog("" + e.message)
            }
        }
    }

    fun onCarChange(newValue: String) {
        if (newValue.length <= 40) {
            uiState.value = uiState.value.copy(
                car = newValue
            )
        }
    }

    fun onDateSelected(newDate: Long?) {
        setDateUiState(newDate)
    }

    fun onCostChange(newValue: String) {
        if (newValue.length > 6) return
        val costDouble = newValue.toDoubleLocale()
        println(costDouble)
        val validInput = newValue.isEmpty() || newValue.toStringLocale().matches(numberRegex)

        if (validInput && costDouble != null) {
            uiState.value = uiState.value.copy(
                costInput = newValue.toStringLocale(),
                cost = costDouble,
                costError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                costInput = newValue.toStringLocale(),
                cost = 0.0,
                costError = "Ungültige Eingabe"
            )
        }
    }

    fun onFuelAmountChange(newValue: String) {
        if (newValue.length > 6) return
        val fuelAmountDouble = newValue.toDoubleLocale()
        val validInput = newValue.isEmpty() || newValue.matches(numberRegex)

        if (validInput && fuelAmountDouble != null) {
            uiState.value = uiState.value.copy(
                fuelAmountInput = newValue.toStringLocale(),
                fuelAmount = fuelAmountDouble,
                fuelAmountError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                fuelAmountInput = newValue,
                fuelAmount = 0.0,
                fuelAmountError = "Ungültige Eingabe"
            )
        }
    }

    fun onKilometersChange(newValue: String) {
        if (newValue.length > 7) return
        val kilometersInt = newValue.toIntOrNull()
        if ((newValue.isEmpty() || newValue.matches(numberRegex)) && kilometersInt != null) {
            uiState.value = uiState.value.copy(
                kilometersInput = newValue, kilometers = kilometersInt, kilometersError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                kilometersInput = newValue, kilometers = 0, kilometersError = "Ungültige Eingabe"
            )
        }
    }

    fun onHasRefueledFully(newVale: Boolean) {
        uiState.value = uiState.value.copy(
            hasRefueledFully = newVale
        )
    }

    fun addEntry() {
        val newEntry = Receipt(
            car = uiState.value.car,
            date = uiState.value.offsetDateTime,
            cost = uiState.value.cost,
            fuelAmount = uiState.value.fuelAmount,
            kilometerReading = uiState.value.kilometers,
            hasRefueledFully = uiState.value.hasRefueledFully,
        )
        postFuelReceipt(newEntry)
        uiState.value = uiState.value.copy(
            car = "",
            cost = 0.0,
            costInput = "",
            fuelAmount = 0.0,
            fuelAmountInput = "",
            kilometers = 0,
            kilometersInput = "",
            hasRefueledFully = false
        )
        setDateUiState(System.currentTimeMillis())
    }
}