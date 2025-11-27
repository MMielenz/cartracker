package com.mmielenz.cartracker.feature_graphs.horizontalPages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.ui.components.ChoiceBox
import com.mmielenz.cartracker.core.ui.components.FuelReceipt
import com.mmielenz.cartracker.core.ui.components.SimpleScrollbar


@Composable
fun FuelReceiptsPage(
    receipts: List<Receipt>,
    selectedCar: Car,
    cars: List<Car>,
    onCarChange: (Car) -> Unit,
    enabled: Boolean

) {
    val listState = rememberLazyListState()

    HorizontalPage("Gespeicherte Tankbelege") {
        Column(
            verticalArrangement = Arrangement.spacedBy(25.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Filter:")

                Spacer(modifier = Modifier.width(40.dp))

                ChoiceBox(
                    value = selectedCar,
                    items = cars,
                    onAction = { onCarChange(it) },
                    labelText = "Auto",
                    icon = Icons.Default.DirectionsCar,
                    iconDescription = "Auto auswählen",
                    enabled = enabled
                )
            }

            Box(modifier = Modifier.fillMaxSize()) {
                if (receipts.isEmpty()) {
                    Text("Keine Tankbelege verfügbar")
                } else {

                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .fillMaxSize()
                    ) {
                        items(receipts) { currentEntry ->
                            FuelReceipt(currentEntry, Modifier.fillMaxWidth())
                        }
                    }

                    SimpleScrollbar(
                        listState = listState,
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(6.dp)
                            .align(Alignment.TopEnd)
                    )
                }
            }
        }
    }
}