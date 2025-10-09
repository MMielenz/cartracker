package com.mmielenz.cartracker.feature_graphs.horizontalPages

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.ui.components.FuelReceipt

@Composable
fun FuelReceiptsPage(
    receipts: List<Receipt>
) {
    HorizontalPage("Gespeicherte Tankbelege") {
        LazyColumn(
            modifier = Modifier
                .weight(1f) // nimmt restlichen Platz ein
                .fillMaxWidth()
        ) {
            items(receipts) { currentEntry ->
                FuelReceipt(currentEntry, Modifier.fillMaxSize())
            }
        }
    }
}