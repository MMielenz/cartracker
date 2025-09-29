package com.mmielenz.cartracker.feature_fuelReceipt

//import android.widget.Button
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.viewmodel.compose.viewModel
//
//@Composable
//fun FuelReceiptScreen(fuelReceiptViewModel: FuelReceiptViewModel = viewModel()) {
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp)
//    ) {
//        Button(
//            onClick = {
//                fuelReceiptViewModel.loadData()
//            }
//        ) {
//            Text("Daten laden")
//        }
//
//        Text(text = fuelReceiptViewModel.Receipt.value?.car ?: "bruh")
//    }
//}

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.ui.components.DatePickerModal
import com.mmielenz.cartracker.core.ui.components.HeaderLarge
import com.mmielenz.cartracker.core.ui.components.InputTextField

@Composable
fun FuelReceiptScreen(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val apiService = RetrofitClient.create(context) // Dein Retrofit mit AuthInterceptor

    val viewModel: FuelReceiptViewModel = viewModel(
        factory = FuelReceiptViewModelFactory(apiService)
    )

    val state = viewModel.uiState.value
    val focusManager = LocalFocusManager.current
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        HeaderLarge("Tankbelegerfassung")

        OutlinedTextField(
            value = state.car,
            onValueChange = { viewModel.onCarChange(it) },
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Auto") },
//            readOnly = true,
            singleLine = true,
            enabled = true, // wichtig: damit es klickbar wirkt
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = "Datum auswählen"
                )
            },
//            // Klick abfangen
//            interactionSource = remember { MutableInteractionSource() }.also { source ->
//                LaunchedEffect(source) {
//                    source.interactions.collect { interaction ->
//                        if (interaction is PressInteraction.Release) {
//                            showDatePicker = true
//                        }
//                    }
//                }
//            }
        )


        OutlinedTextField(
            value = state.formatted,
            onValueChange = { },
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Datum") },
            readOnly = true,
            enabled = true, // wichtig: damit es klickbar wirkt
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
//            error = state.costError
        )

        InputTextField(
            textValue = state.fuelAmountInput,
            onValueChange = { viewModel.onFuelAmountChange(it) },
            textLabel = "Menge in Liter",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
//            error = state.fuelAmountError
        )


//        LazyColumn(
//            modifier = Modifier
//                .weight(1f) // nimmt restlichen Platz ein
//                .fillMaxWidth()
//        ) {
//            items(state.dataEntrys) { currentEntry ->
//                Text(currentEntry.toString())
//            }
//        }

        Button(
            onClick = {
                viewModel.addEntry()
                focusManager.clearFocus()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 0.dp, vertical = 15.dp)
                .height(60.dp),
//            enabled = state.costError == null && state.fuelAmountError == null
        ) {
            Text("Hinzufügen")
        }
    }
}
