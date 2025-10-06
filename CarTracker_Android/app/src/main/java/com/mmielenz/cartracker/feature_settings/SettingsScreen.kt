package com.mmielenz.cartracker.feature_settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.HeaderLarge
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel(),
    onLogout: () -> Unit
) {
    val state = viewModel.uiState.value

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LaunchedEffect(Unit) {
            viewModel.logOutEvent.collectLatest {
                onLogout()
            }
        }

        HeaderLarge("Einstellungen")

        Text(text = "Hallo ${state.email}!")


        Button(
            onClick = {
                viewModel.onLogOut()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Text("Logout")
        }
    }
}