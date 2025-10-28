package com.mmielenz.cartracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.navigation.Destination
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.ui.components.BottomNavigationBar
import com.mmielenz.cartracker.core.ui.theme.CarTrackerTheme
import com.mmielenz.cartracker.core.util.JwtUtils
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if there is a token
        val authManager = AuthManager(applicationContext)
        var isChecking = true
        var startDestination: Destination = Destination.AUTHENTICATION
        lifecycleScope.launch {
            val hasValidtoken = JwtUtils.hasValidToken(authManager.getToken())
            if (hasValidtoken) {
                startDestination = Destination.FUEL_RECEIPT
            }
            isChecking = false
        }

        // Splashscreen
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                isChecking
            }
            setOnExitAnimationListener { screen ->
                val iconView = screen.iconView

                iconView.animate()
                    .translationX(-iconView.width.toFloat()) // nach links
                    .alpha(0f) // optional: fade out
                    .setDuration(500L) // Dauer in ms
                    .withEndAction {
                        // SplashScreen entfernen, wenn Animation fertig
                        screen.remove()
                    }
                    .start()
            }
        }

        enableEdgeToEdge()
        // RetrofitClient initialisieren
        RetrofitClient.init(applicationContext)

        setContent {
            CarTrackerTheme {
                val navController = rememberNavController()
                BottomNavigationBar(navController, startDestination)
            }
        }
    }
}