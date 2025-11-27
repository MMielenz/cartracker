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

    fun onCarChange(newValue: Car) {
        uiState.value = uiState.value.copy(
            car = newValue
        )
    }

    fun loadData() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getReceipts()
                var receipts: List<Receipt> = listOf()
                if (response.isSuccessful) {
                    receipts = response.body()?.data!!
                }

                println(receipts[0])
                uiState.value = uiState.value.copy(
                    receipts = receipts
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