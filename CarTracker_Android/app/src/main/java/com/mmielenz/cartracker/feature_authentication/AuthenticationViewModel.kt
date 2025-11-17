package com.mmielenz.cartracker.feature_authentication

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.models.UserCredentials
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.SnackbarManager
import com.mmielenz.cartracker.core.util.SnackbarType
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class AuthenticationViewModel(application: Application) : AndroidViewModel(application) {
    var uiState = mutableStateOf(AuthenticationUiState())
        private set

    private val _loginSuccessEvent = MutableSharedFlow<Unit>()
    val loginSuccessEvent = _loginSuccessEvent.asSharedFlow()
    private val _errorEvent = MutableSharedFlow<String>()
    val errorEvent = _errorEvent.asSharedFlow()
    private val authManager = AuthManager(application.applicationContext)
    val initValues = uiState.value;


    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }

    fun onEmailChange(newValue: String) {
        uiState.value = uiState.value.copy(
            email = newValue
        )
    }

    fun onPasswordChange(newValue: String) {
        val passwordError =
            if (uiState.value.showLogin || newValue == uiState.value.password2) null else "Passwörter stimmen nicht überein"
        uiState.value = uiState.value.copy(
            password = newValue,
            passwordError = passwordError,
            password2Error = passwordError
        )
    }

    fun onPassword2Change(newValue: String) {
        val passwordError =
            if (newValue == uiState.value.password) null else "Passwörter stimmen nicht überein"
        uiState.value = uiState.value.copy(
            password2 = newValue,
            passwordError = passwordError,
            password2Error = passwordError
        )
    }

    fun onChangeAuthentication() {
        if (uiState.value.showLogin) {
            uiState.value = uiState.value.copy(
                showLogin = false,
                authenticationText = "Registrierung",
                changeAuthenticationText = "Schon ein Account? Hier klicken zum Anmelden"
            )
        } else {
            uiState.value = uiState.value.copy(
                showLogin = true,
                authenticationText = initValues.authenticationText,
                changeAuthenticationText = initValues.changeAuthenticationText
            )
        }
        clearPasswords()
    }

    private fun clearPasswords() {
        uiState.value = uiState.value.copy(
            password = "",
            passwordError = null,
            password2 = "",
            password2Error = null,
        )
    }

    fun onAuthenticaion() {
        val credentials = UserCredentials(uiState.value.email, uiState.value.password)

        viewModelScope.launch {
            setLoading(true)
            try {
                if (uiState.value.showLogin) {
                    val response = RetrofitClient.apiService.login(
                        credentials
                    )
                    if (response.isSuccessful) {
                        val token = response.body()?.data?.token
                        if (token != null) {
                            ApiLog("Login erfolgreich")
                            authManager.saveToken(token)
                            _loginSuccessEvent.emit(Unit)
                        } else {
                            ApiLog("was kapput")
                        }
                    } else {
                        ApiLog("Kein Token erhalten")
                        when (response.code()) {
                            401 -> _errorEvent.emit("Ungültige Anmeldedaten")
                            500 -> _errorEvent.emit("Serverfehler, bitte später erneut versuchen")
                            else -> _errorEvent.emit("Fehler: ${response.code()}")
                        }
                    }
                } else {
                    val response = RetrofitClient.apiService.register(
                        credentials
                    )
                    if (response.isSuccessful) {
                        val token = response.body()?.data?.token
                        if (token != null) {
                            ApiLog("Registrierung erfolgreich")
                            authManager.saveToken(token)
                            _loginSuccessEvent.emit(Unit)
                        } else {
                            ApiLog("Registrierung fehlgeschlagen")
                            _errorEvent.emit("Registrierung fehlgeschlagen")
                        }
                    } else {
                        ApiLog("Kein Token erhalten")
                        when (response.code()) {
                            401 -> SnackbarManager.showMessage(
                                message = "Ungültige Registrierungsdaten",
                                SnackbarType.Error
                            )

                            500 -> SnackbarManager.showMessage(
                                message = "Serverfehler, bitte später erneut versuchen",
                                SnackbarType.Error
                            )

                            else -> SnackbarManager.showMessage(
                                message = "Fehler: ${response.code()}",
                                SnackbarType.Error
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
            } finally {
                setLoading(false)
                clearPasswords()
            }
        }
    }

    fun isAuthButtonEnabled(): Boolean {
        if (uiState.value.isLoading) {
            return false
        }
        if (!uiState.value.showLogin && uiState.value.passwordError != null) {
            return false
        }
        return true
    }
}