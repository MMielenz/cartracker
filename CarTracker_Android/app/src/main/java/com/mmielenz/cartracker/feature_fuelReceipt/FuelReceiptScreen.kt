package com.mmielenz.cartracker.feature_fuelReceipt

import android.widget.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FuelReceiptScreen(fuelReceiptViewModel: FuelReceiptViewModel = viewModel()) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = {
                fuelReceiptViewModel.loadData()
            }
        ) {
            Text("Daten laden")
        }

        Text(text = fuelReceiptViewModel.Receipt.value?.car ?: "bruh")
    }
}