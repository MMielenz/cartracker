package com.mmielenz.cartracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.navigation.Destination
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.ui.components.BottomNavigationBar
import com.mmielenz.cartracker.core.ui.theme.CarTrackerTheme
import com.mmielenz.cartracker.core.ui.theme.DarkGreen
import com.mmielenz.cartracker.core.util.JwtUtils
import com.mmielenz.cartracker.core.util.SnackbarManager
import com.mmielenz.cartracker.core.util.SnackbarMessageSerializer
import com.mmielenz.cartracker.core.util.SnackbarType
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
                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(Unit) {
                    SnackbarManager.messages.collect { msg ->
                        snackbarHostState.currentSnackbarData?.dismiss()
                        snackbarHostState.showSnackbar(message = SnackbarMessageSerializer.toString(msg))
                    }
                }

                Scaffold(
                    snackbarHost = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 90.dp, start = 10.dp, end = 10.dp)
                        ) {
                            SnackbarHost(hostState = snackbarHostState) { snackbarData ->

                                val decoded = remember(snackbarData.visuals.message) {
                                    SnackbarMessageSerializer.fromString(snackbarData.visuals.message)
                                }

                                val containerColor = when (decoded.type) {
                                    SnackbarType.Info -> MaterialTheme.colorScheme.primary
                                    SnackbarType.Success -> DarkGreen
                                    SnackbarType.Error -> MaterialTheme.colorScheme.error
                                }

                                val contentColor = when (decoded.type) {
                                    SnackbarType.Info -> MaterialTheme.colorScheme.onPrimary
                                    SnackbarType.Success -> MaterialTheme.colorScheme.onPrimary
                                    SnackbarType.Error -> MaterialTheme.colorScheme.onError
                                }

                                Snackbar(
                                    modifier = Modifier.height(60.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    containerColor = containerColor,
                                    contentColor = contentColor,
                                ) {
                                    Text(decoded.message)
                                }
                            }
                        }
                    }
                ) { padding ->
                    val navController = rememberNavController()
                    BottomNavigationBar(navController, startDestination, Modifier.padding(padding))
                }
            }
        }
    }
}