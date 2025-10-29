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

        val splashScreen = installSplashScreen()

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

        splashScreen.setKeepOnScreenCondition { isChecking }

        splashScreen.setOnExitAnimationListener { screen ->
            enableEdgeToEdge()
            val iconView = screen.iconView
            iconView.animate()
                .translationX(-iconView.width.toFloat())
                .alpha(0f)
                .setDuration(500L)
                .withEndAction { screen.remove() }
                .start()
        }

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