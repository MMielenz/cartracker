package com.mmielenz.cartracker.feature_fuelReceipt


import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.toOffsetDateTime
import kotlinx.coroutines.launch

class FuelReceiptViewModel : ViewModel() {
    var uiState = mutableStateOf(FuelReceiptUiState())
        private set

    private val numberRegex = Regex("^\\d*(?:[.,]\\d{1,2})?$")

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
        Log.d("Api", "halloWelt")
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
        if (newValue.length <= 100) {
            uiState.value = uiState.value.copy(
                car = newValue
            )
        }
    }

    fun onDateSelected(newDate: Long?) {
        setDateUiState(newDate)
    }

    fun onCostChange(newValue: String) {
        val costDouble = newValue.toDoubleOrNull()
        if ((newValue.isEmpty() || newValue.matches(numberRegex)) && costDouble != null) {
            uiState.value = uiState.value.copy(
                costInput = newValue, cost = costDouble, costError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                costInput = newValue, cost = 0.0, costError = "Ungültige Eingabe"
            )
        }
    }

    fun onFuelAmountChange(newValue: String) {
        val fuelAmountDouble = newValue.toDoubleOrNull()
        if ((newValue.isEmpty() || newValue.matches(numberRegex)) && fuelAmountDouble != null) {
            uiState.value = uiState.value.copy(
                fuelAmountInput = newValue, fuelAmount = fuelAmountDouble, fuelAmountError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                fuelAmountInput = newValue, fuelAmount = 0.0, fuelAmountError = "Ungültige Eingabe"
            )
        }
    }

    fun onKilometersChange(newValue: String) {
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
            fuelAmountInput = ""
        )
        setDateUiState(System.currentTimeMillis())
    }
}