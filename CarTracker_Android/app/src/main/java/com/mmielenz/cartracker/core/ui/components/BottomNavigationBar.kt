package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mmielenz.cartracker.core.navigation.AppNavHost
import com.mmielenz.cartracker.core.navigation.Destination
import com.mmielenz.cartracker.core.ui.theme.LightBlue


@Composable
fun BottomNavigationBar(startDestination: Destination, modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

//    val startDestinationNavBar = Destination.FUEL_RECEIPT
//    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestinationNavBar.ordinal) }

    val destinationsInBar = Destination.entries.filter { it.showInBottomBar }

    // Wähle den Index basierend auf der aktuellen Route
    val selectedIndex = destinationsInBar.indexOfFirst { it.route == currentRoute }
        .takeIf { it >= 0 } ?: 0  // Fallback auf 0 falls Route nicht gefunden


    var lastClickTime by remember { mutableLongStateOf(0L) }
    val cooldown = 300L // ms


    Scaffold(
        bottomBar = {
            val destination = Destination.entries.find { it.route == currentRoute }
            if (destination?.showInBottomBar == true) {
                NavigationBar(
                    windowInsets = NavigationBarDefaults.windowInsets,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ) {
                    Destination.entries
                        .filter { it.showInBottomBar }
                        .forEachIndexed { index, destination ->
                            NavigationBarItem(
                                selected = selectedIndex == index,
                                onClick = {
                                    val now = System.currentTimeMillis()
//                                    if (now - lastClickTime > cooldown && selectedDestination != index) {
                                    if (now - lastClickTime > cooldown) {
                                        lastClickTime = now
                                        navController.navigate(route = destination.route)
                                        {
                                            launchSingleTop = true
                                            restoreState = true
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                        }
//                                        selectedDestination = index
                                    }
                                },
                                icon = {
                                    destination.icon?.let { icon ->
                                        Icon(
                                            icon,
                                            contentDescription = destination.contentDescription
                                        )
                                    }
                                },
                                label = {
                                    destination.label?.let { Text(it) }
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = LightBlue // Hintergrundkreis des ausgewählten Icons
                                )
                            )
                        }
                }
            }
        }
    )
    { contentPadding ->
        AppNavHost(navController, startDestination, modifier = Modifier.padding(contentPadding))
    }
}