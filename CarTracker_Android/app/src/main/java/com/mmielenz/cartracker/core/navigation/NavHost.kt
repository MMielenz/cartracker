package com.mmielenz.cartracker.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mmielenz.cartracker.feature_authentication.AuthenticationScreen
import com.mmielenz.cartracker.feature_driveTracker.DriveTrackerScreen
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptScreen
import com.mmielenz.cartracker.feature_graphs.GraphsScreen
import com.mmielenz.cartracker.feature_oneTimeLogin.OneTimeLoginScreen
import com.mmielenz.cartracker.feature_settings.SettingsScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController,
        startDestination = startDestination.route,
//        enterTransition = { EnterTransition.None },
//        exitTransition = { ExitTransition.None },
//        popEnterTransition = { EnterTransition.None },
//        popExitTransition = { ExitTransition.None }
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    Destination.AUTHENTICATION -> AuthenticationScreen(
                        modifier,
                        onLoginSuccess = {
                            navController.navigate(Destination.FUEL_RECEIPT.route) {
                                popUpTo(Destination.AUTHENTICATION.route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }, onOneTimeLogin = {
                            navController.navigate(Destination.ONE_TIME_LOGIN.route) {
                                launchSingleTop = true
                            }
                        })
                    Destination.ONE_TIME_LOGIN -> OneTimeLoginScreen(
                        modifier,
                        onLoginSuccess = {
                            navController.navigate(Destination.FUEL_RECEIPT.route) {
                                popUpTo(Destination.ONE_TIME_LOGIN.route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        })

                    Destination.FUEL_RECEIPT -> FuelReceiptScreen(modifier)
                    Destination.DRIVE_TRACKER -> DriveTrackerScreen(modifier)
                    Destination.GRAPHS -> GraphsScreen(modifier)
                    Destination.SETTINGS -> SettingsScreen(modifier, onLogout = {
                        navController.navigate(Destination.AUTHENTICATION.route) {
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    })
                }
            }
        }
    }
}
