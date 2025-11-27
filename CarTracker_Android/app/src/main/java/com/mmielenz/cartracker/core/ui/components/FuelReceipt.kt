package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmielenz.cartracker.core.models.FuelType
import com.mmielenz.cartracker.core.models.Receipt
import com.mmielenz.cartracker.core.ui.theme.LightGreen
import com.mmielenz.cartracker.core.util.formatGerman
import com.mmielenz.cartracker.core.util.toStringLocale
import java.util.Locale


@Composable
fun FuelReceipt(
    receipt: Receipt,
    modifier: Modifier
) {
    val pricePerLiter = if (receipt.fuelAmount == 0.0) 0.0 else receipt.cost / receipt.fuelAmount
    val formattedPricePerLiter = String.format(Locale.getDefault(), "%.3f", pricePerLiter)

    Column(
        modifier = modifier
            .padding(bottom = 10.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(all = 15.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "${receipt.date.formatGerman()} - ${receipt.Car?.name}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            if (receipt.hasRefueledFully) {
                Text(
                    text = "Vollgetankt",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = LightGreen,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.End,
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "${receipt.fuelAmount.toStringLocale()} Liter für ${receipt.cost.toStringLocale()} Euro")
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            Text(text = "$formattedPricePerLiter Euro pro Liter")

            Text(
                text = if (receipt.Car?.fuelType == FuelType.PETROL) "Benzin" else "Diesel",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.End,
            )
        }
    }
}