package com.mmielenz.cartracker.feature_settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GasMeter
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.ChoiceBox
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.InputTextField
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

        Header("Einstellungen")

        Text(text = "Hallo ${state.email}!")




        if (state.isAddingCar) {
            OutlinedCard(
                modifier = Modifier.padding(top = 40.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Header(text = "Neues Auto anlegen", large = false)
                    InputTextField(
                        textValue = state.carName,
                        onValueChange = { viewModel.onCarNameInput(it) },
                        textLabel = "Bezeichnung oder Name",
//                error = state.fuelAmountError,
//                enabled = !state.isLoading
                    )
                    ChoiceBox(
                        value = state.fuelType,
                        items = state.fuelTypes,
                        onAction = { viewModel.onFuelTypeChange(it) },
                        labelText = "Kraftstoffart",
                        icon = Icons.Default.GasMeter,
                        iconDescription = "Auto auswählen",
                        enabled = !state.isLoading
                    )
                    Button(
                        onClick = {
                            viewModel.onAddCar()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    ) {
                        Text("Anlegen")
                    }
                }
            }
        } else {
            Button(
                onClick = {
                    viewModel.onIsAddingCar()
                },
                modifier = Modifier
                    .padding(top = 40.dp)
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Text("Neues Auto anlegen")
            }
        }



        Button(
            onClick = {
                viewModel.onLogOut()
            },
            modifier = Modifier
                .padding(top = 40.dp)
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Text("Logout")
        }
    }
}