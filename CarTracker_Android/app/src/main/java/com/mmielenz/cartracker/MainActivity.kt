package com.mmielenz.cartracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.mmielenz.cartracker.core.ui.components.BottomNavigationBar
import com.mmielenz.cartracker.core.navigation.Destination
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.ui.theme.CarTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // RetrofitClient initialisieren
        RetrofitClient.init(applicationContext)


        setContent {
            CarTrackerTheme {
                val navController = rememberNavController()
                BottomNavigationBar(navController, Destination.AUTHENTICATION)
            }
        }
    }
}