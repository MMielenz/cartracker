package com.mmielenz.cartracker.feature_settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.HeaderLarge
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptViewModel

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: FuelReceiptViewModel = viewModel(),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) { HeaderLarge("Einstellungen") }
}