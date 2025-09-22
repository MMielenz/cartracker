package com.mmielenz.cartracker.feature_fuelReceipt

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FuelReceiptViewModel : ViewModel() {


    private val _receipt = MutableStateFlow<Receipt?>(null)
    val Receipt: StateFlow<Receipt?> = _receipt


    fun loadData() {
        Log.d("Api", "halloWelt")
        viewModelScope.launch {
            try {
                val result = RetrofitClient.apiService.getReceipts()
                _receipt.value = result.data[0];
                Log.d("ApiResponse", "Received users: ")  // Log-Ausgabe hier
            } catch (e: Exception) {
                _receipt.value = Receipt("shit", "kacke", "fehler", "nah")
                e.message?.let { Log.d("ApiResponse", it) }  // Log-Ausgabe hier
            }
        }
    }
}