package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.util.formatGerman

@Composable
fun FuelReceipt(
    receipt: Receipt,
    modifier: Modifier
) {
    Column(modifier = modifier.padding(bottom = 10.dp)) {
        Row (modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,){
            Text(text= receipt.date.formatGerman())
            Text(text = receipt.car)
        }
        Row (modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,) {
            Text(text= "${receipt.fuelAmount} Liter")
            Text(text= "${receipt.cost} Euro")
        }
    }
}