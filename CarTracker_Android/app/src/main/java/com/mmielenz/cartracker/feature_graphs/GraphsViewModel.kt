package com.mmielenz.cartracker.feature_graphs


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.SnackbarManager
import kotlinx.coroutines.launch

class GraphsViewModel : ViewModel() {
    var uiState = mutableStateOf(GraphsUiState())
        private set

    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }

    private fun getFilteredReceipts(filter: Car): List<Receipt> {
        var filteredReceipts = uiState.value.receipts
        if (filter.id != defaultCar.id) {
            filteredReceipts = uiState.value.receipts.filter { receipt -> receipt.Car?.id == filter.id }
        }
        return filteredReceipts
    }

    fun onCarChange(newValue: Car) {
        val filtered = getFilteredReceipts(newValue)
        uiState.value = uiState.value.copy(
            car = newValue,
            filteredReceipts = filtered
        )
    }

    fun loadData() {
        viewModelScope.launch {
            try {
                val receiptsResponse = RetrofitClient.apiService.getReceipts()
                var receipts: List<Receipt> = listOf()
                if (receiptsResponse.isSuccessful) {
                    receipts = receiptsResponse.body()?.data!!
                }
                uiState.value = uiState.value.copy(
                    receipts = receipts
                )

                val carsResponse = RetrofitClient.apiService.getCars()
                var cars: List<Car> = listOf()
                if (carsResponse.isSuccessful) {
                    cars = carsResponse.body()?.data!!
                }

                val filtered = getFilteredReceipts(uiState.value.car)
                uiState.value = uiState.value.copy(
                    filteredReceipts = filtered,
                    cars = listOf(defaultCar) + cars
                )
            } catch (e: Exception) {
                ApiLog("Fehler: ${e.message}")
                SnackbarManager.showNoServerConnection()
            } finally {
                setLoading(false)
            }
        }
    }
}