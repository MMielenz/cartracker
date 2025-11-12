package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.FuelType

@Composable
fun Car(
    car: Car,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(bottom = 10.dp)
            .clip(shape = RoundedCornerShape(15.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(all = 15.dp),
        ) {
        Text(
            text = "${car.name} - ${if (car.fuelType == FuelType.PETROL) "Benzin" else "Diesel"}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}