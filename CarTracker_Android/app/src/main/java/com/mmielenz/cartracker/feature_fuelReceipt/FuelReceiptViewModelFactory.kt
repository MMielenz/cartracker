package com.mmielenz.cartracker.feature_fuelReceipt

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mmielenz.cartracker.core.network.ApiService

class FuelReceiptViewModelFactory(
    private val apiService: ApiService
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FuelReceiptViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FuelReceiptViewModel(apiService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}