package com.mmielenz.cartracker.feature_fuelReceipt


import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.ui.components.ChoiceBox
import com.mmielenz.cartracker.core.ui.components.DatePickerModal
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.InputTextField
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.core.ui.components.SimpleCheckbox
import kotlinx.coroutines.delay

@Composable
fun FuelReceiptScreen(
    modifier: Modifier = Modifier,
    viewModel: FuelReceiptViewModel = viewModel(),
) {
    val state = viewModel.uiState.value
    val focusManager = LocalFocusManager.current
    var showDatePicker by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(2000)
        viewModel.loadData()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (state.isLoading) {
            LoadingIndicator()
        }


        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 15.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Header("Tankbelegerfassung")


            ChoiceBox<Car>(
                value = viewModel.uiState.value.car,
                items = viewModel.uiState.value.cars,
                onAction = { viewModel.onCarChange(it) },
                labelText = "Auto",
                icon = Icons.Default.DirectionsCar,
                iconDescription = "Auto auswählen",
                enabled = !viewModel.uiState.value.isLoading
            )

            OutlinedTextField(
                value = state.formatted,
                onValueChange = { },
                modifier = Modifier
                    .fillMaxWidth(),
                label = { Text("Datum") },
                readOnly = true,
                enabled = !state.isLoading,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Datum auswählen"
                    )
                },
                // Klick abfangen
                interactionSource = remember { MutableInteractionSource() }.also { source ->
                    LaunchedEffect(source) {
                        source.interactions.collect { interaction ->
                            if (interaction is PressInteraction.Release) {
                                showDatePicker = true
                            }
                        }
                    }
                }
            )

            if (showDatePicker) {
                DatePickerModal(
                    onDateSelected = { dateMillis ->
                        viewModel.onDateSelected(dateMillis)
                    },
                    onDismiss = { showDatePicker = false }
                )
            }

            InputTextField(
                textValue = state.costInput,
                onValueChange = { viewModel.onCostChange(it) },
                textLabel = "Kosten",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                error = state.costError,
                enabled = !state.isLoading
            )

            InputTextField(
                textValue = state.fuelAmountInput,
                onValueChange = { viewModel.onFuelAmountChange(it) },
                textLabel = "Menge in Liter",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                error = state.fuelAmountError,
                enabled = !state.isLoading
            )

            InputTextField(
                textValue = state.kilometersInput,
                onValueChange = { viewModel.onKilometersChange(it) },
                textLabel = "Kilometerstand",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                error = state.kilometersError,
                enabled = !state.isLoading,
                isLastField = true,
            )

            SimpleCheckbox(
                text = "Vollgetankt:",
                checked = state.hasRefueledFully,
                onCheckedChange = { viewModel.onHasRefueledFully(it) },
                enabled = !state.isLoading
            )

            Button(
                onClick = {
                    viewModel.addEntry()
                    focusManager.clearFocus()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 0.dp, vertical = 15.dp)
                    .padding(top = 20.dp)
                    .height(60.dp),
                enabled = viewModel.isButtonAddEnabled()
            ) {
                Text("Hinzufügen")
            }
        }

    }

}
