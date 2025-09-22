package com.mmielenz.cartracker

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.ui.theme.CarTrackerTheme
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptScreen
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            CarTrackerTheme {
                FuelReceiptScreen()
            }
        }
    }
}