package com.mmielenz.cartracker.feature_graphs


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class GraphsViewModel : ViewModel() {
    var uiState = mutableStateOf(GraphsUiState())
        private set


//    fun addEntry() {
//        val currentList = uiState.value.dataEntrys
//        val newEntry = Receipt(
//            car = uiState.value.car,
//            date = uiState.value.offsetDateTime,
//            cost = uiState.value.cost,
//            fuelAmount = uiState.value.fuelAmount
//        )
//        postFuelReceipt(newEntry)
//        uiState.value = uiState.value.copy(
//            dataEntrys = currentList + newEntry,
//            car = "",
//            cost = 0.0,
//            costInput = "",
//            fuelAmount = 0.0,
//            fuelAmountInput = ""
//        )
//        setDateUiState(System.currentTimeMillis())
//    }
}