package com.mmielenz.cartracker.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Settings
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
    DRIVE_TRACKER(
        route = "drive_tracker",
        label = "Fahrt",
        icon = Icons.Default.DirectionsCar,
        contentDescription = "Drive Tracker"
    ),
    GRAPHS(
        route = "graphs",
        label = "Statistiken",
        icon = Icons.Default.AutoGraph,
        contentDescription = "Graphs"
    ),
    SETTINGS(
        route = "settings",
        label = "Einstellungen",
        icon = Icons.Default.Settings,
        contentDescription = "Settings"
    ),
    AUTHENTICATION(route = "authentication", showInBottomBar = false),
    ONE_TIME_LOGIN(route = "one_time_authentication", showInBottomBar = false),
}