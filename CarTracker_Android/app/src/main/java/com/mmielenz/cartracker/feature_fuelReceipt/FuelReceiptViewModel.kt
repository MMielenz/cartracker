package com.mmielenz.cartracker.feature_fuelReceipt


import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.SnackbarManager
import com.mmielenz.cartracker.core.util.SnackbarType
import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.toDoubleLocale
import com.mmielenz.cartracker.core.util.toOffsetDateTime
import com.mmielenz.cartracker.core.util.toStringLocale
import kotlinx.coroutines.launch

class FuelReceiptViewModel : ViewModel() {
    var uiState = mutableStateOf(FuelReceiptUiState())
        private set

    private val numberRegex = Regex("^\\d+(?:[.,]\\d{1,2})?$")

    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }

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
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.postReceipt(receipt)
                if (response.isSuccessful) {
                    SnackbarManager.showSuccessfulAdded()
                } else {
                    SnackbarManager.showMessage("Fehler beim speichern", SnackbarType.Error)
                }
                ApiLog("" + response.body()?.success)
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
                ApiLog("" + e.message)
            } finally {
                setLoading(false)
            }
        }
    }

    fun onCarChange(newValue: Car?) {
        uiState.value = uiState.value.copy(
            car = newValue
        )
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
            carId = uiState.value.car?.id,
            Car = null,
            date = uiState.value.offsetDateTime,
            cost = uiState.value.cost,
            fuelAmount = uiState.value.fuelAmount,
            kilometerReading = uiState.value.kilometers,
            hasRefueledFully = uiState.value.hasRefueledFully,
        )
        postFuelReceipt(newEntry)
        uiState.value = uiState.value.copy(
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

    fun loadData() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getCars()
                var cars: List<Car> = listOf();
                if (response.isSuccessful) {
                    cars = response.body()?.data!!
                } else {
                    SnackbarManager.showMessage(
                        "Es konnten keine Tankbelege geladen werden",
                        SnackbarType.Error
                    )
                }
                println(response)

                var setCar: Car? = null
                if (uiState.value.car != null) {
                    setCar = uiState.value.car
                } else if (cars.isNotEmpty()) {
                    setCar = cars[0]
                }
                uiState.value = uiState.value.copy(
                    cars = cars,
                    car = setCar
                )
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
                ApiLog("Fehler: ${e.message}")
            } finally {
                setLoading(false)
            }
        }
    }

    fun isButtonAddEnabled(): Boolean {
        val state = uiState.value
        if (!state.isLoading
            && state.car != null
            && state.cost > 0.0
            && state.costError == null
            && state.fuelAmount > 0.0
            && state.fuelAmountError == null
            && state.kilometers > 0.0
            && state.kilometersError == null
        ) {
            return true
        }

        return false

    }
}