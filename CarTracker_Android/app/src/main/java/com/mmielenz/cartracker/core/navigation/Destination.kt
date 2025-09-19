package com.mmielenz.cartracker.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String? = null,
    val icon: ImageVector? = null,
    val contentDescription: String? = null,
    val showInBottomBar: Boolean = true
) {
    FUEL_RECEIPT(
        route = "fuel_receipt",
        label = "Beleg",
        icon = Icons.Default.LocalGasStation,
        contentDescription = "Fuel Receipt"
    ),

    LOGIN(route = "login", showInBottomBar = false)

}