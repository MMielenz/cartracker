package com.mmielenz.cartracker.feature_graphs.horizontalPages

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.ui.components.FuelReceipt
import com.mmielenz.cartracker.core.ui.components.SimpleScrollbar


@Composable
fun FuelReceiptsPage(
    receipts: List<Receipt>
) {
    val listState = rememberLazyListState()

    HorizontalPage("Gespeicherte Tankbelege") {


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