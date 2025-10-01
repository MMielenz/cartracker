package com.mmielenz.cartracker.feature_authentication

import android.app.Application
import androidx.lifecycle.ViewModel
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import android.util.Base64
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.models.UserCredentials
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptUiState
import kotlinx.coroutines.launch

class AuthenticationViewModel(application: Application) : AndroidViewModel(application) {
    var uiState = mutableStateOf(AuthenticationUiState())
        private set

    private val authManager = AuthManager(application.applicationContext)

    val initValues = uiState.value;

    fun onEmailChange(newValue: String) {
        uiState.value = uiState.value.copy(
            email = newValue
        )
    }

    fun onPasswordChange(newValue: String) {
        uiState.value = uiState.value.copy(
            password = newValue
        )
    }

    fun onPassword2Change(newValue: String) {
        uiState.value = uiState.value.copy(
            password2 = newValue
        )
    }

    fun onChangeAuthentication() {
        if (uiState.value.showLogin) {
            uiState.value = uiState.value.copy(
                showLogin = false,
                headerText = "Registrierung",
                changeAuthenticationText = "Schon ein Account? Hier zum Anmelden wechseln"
            )
        } else {
            uiState.value = uiState.value.copy(
                showLogin = true,
                headerText = initValues.headerText,
                changeAuthenticationText = initValues.changeAuthenticationText
            )
        }
    }
//
//    fun setLoading(loading: Boolean) {
//        _uiState.update { it.copy(isLoading = loading) }
//    }

    fun onAuthenticaion() {
        val credentials: UserCredentials = UserCredentials(uiState.value.email, uiState.value.password)
//
//        viewModelScope.launch {
//            setLoading(true)  // Ladezustand AN
//            try {
//                if (uiState.value.showLogin) {
//                    val result = RetrofitClient.apiService.login(
//                        UserCredentials(uiState.value.email, uiState.value.password)
//                    )
//                    val token = result.data?.token
//                    if (token != null) {
//                        authManager.saveToken(token)
//                        ApiLog("Login erfolgreich")
//                    } else {
//                        ApiLog("Kein Token erhalten")
//                    }
//                } else {
//                    val result = RetrofitClient.apiService.register(
//                        UserCredentials(uiState.value.email, uiState.value.password)
//                    )
//                    if (result.success) {
//                        ApiLog("Registrierung erfolgreich")
//                    } else {
//                        ApiLog("Registrierung fehlgeschlagen")
//                    }
//                }
//            } catch (e: Exception) {
//                ApiLog("Fehler: ${e.message}")
//            } finally {
//                setLoading(false)  // Ladezustand AUS
//            }
//        }

        if (uiState.value.showLogin) {
            viewModelScope.launch {
                try {
                    val result = RetrofitClient.apiService.login(credentials)
                    ApiLog("" + result.success)
                    val token = result.data?.token
                    if (token != null) {
                        authManager.saveToken(token)
                        ApiLog("Login success: Token gespeichert")
                    } else {
                        ApiLog("Login fehlgeschlagen: Kein Token")
                    }
                } catch (e: Exception) {
                    ApiLog("" + e.message)
                }
            }
        } else {
            if (uiState.value.password != uiState.value.password2) {
                ApiLog("hell nah falsches Passwort und so")
                return
            }
            viewModelScope.launch {
                try {
                    val result = RetrofitClient.apiService.register(credentials)
                    ApiLog("" + result.success)
                } catch (e: Exception) {
                    ApiLog("" + e.message)
                }
            }
        }
    }
}