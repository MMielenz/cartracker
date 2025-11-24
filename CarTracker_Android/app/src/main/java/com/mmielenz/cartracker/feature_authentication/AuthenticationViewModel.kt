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
    private val authManager = AuthManager(application.applicationContext)
    private val mailRegex = Regex("\\w+@\\w+.\\w+")
    val initValues = uiState.value
    val allowedSpecialCaracters = "!§$%&/()=?_.€<>|"


    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }

    fun onEmailChange(newValue: String) {
        if (newValue.matches(mailRegex)) {
            uiState.value = uiState.value.copy(
                email = newValue,
                emailError = null
            )
        } else {
            uiState.value = uiState.value.copy(
                email = newValue,
                emailError = "Ungültige Mail"
            )
        }
    }

    fun onPasswordChange(newValue: String) {
        var passwordError: String? = null
        if (!uiState.value.showLogin) {
            if (newValue.length < 8) {
                passwordError = "Passwort ist zu kurz"
            } else if (!newValue.contains(Regex("\\d"))) {
                passwordError = "Passwort muss eine Zahl enthalten"
            } else if (!newValue.contains(Regex("[a-z]"))
                || !newValue.contains(Regex("[A-Z]"))
            ) {
                passwordError = "Passwort muss einen Groß- und Kleinbuchstaben enthalten"
            }
        }

        uiState.value = uiState.value.copy(
            password = newValue,
            passwordError = passwordError,
        )
    }

    fun onPassword2Change(newValue: String) {
        var passwordError: String? = null
        if (!uiState.value.showLogin) {
            if (newValue != uiState.value.password) {
                passwordError = "Passwörter stimmen nicht überein"
            }
        }

        uiState.value = uiState.value.copy(
            password2 = newValue,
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
                            401 -> SnackbarManager.showMessage(
                                "Ungültige Anmeldedaten",
                                type = SnackbarType.Error
                            )

                            500 -> SnackbarManager.showMessage(
                                "Serverfehler, bitte später erneut versuchen",
                                type = SnackbarType.Error
                            )

                            else -> SnackbarManager.showMessage(
                                "Fehler: ${response.code()}",
                                type = SnackbarType.Error
                            )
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
                            SnackbarManager.showMessage(
                                "Registrierung erfolgreich",
                                SnackbarType.Info
                            )
                            authManager.saveToken(token)
                            _loginSuccessEvent.emit(Unit)
                        } else {
                            ApiLog("Registrierung fehlgeschlagen")
                            SnackbarManager.showMessage(
                                "Registrierung fehlgeschlagen",
                                SnackbarType.Error
                            )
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
        val state = uiState.value
        if (state.isLoading) {
            return false
        }

        if (state.showLogin
            && state.emailError == null
            && !state.email.isEmpty()
            && !state.password.isEmpty()
        ) {
            return true
        }

        if (!state.showLogin
            && !state.email.isEmpty()
            && !state.password.isEmpty()
            && !state.password2.isEmpty()
            && state.emailError == null
            && state.passwordError == null
        ) {
            return true
        }
        return false
    }
}