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
       handlePasswordInput(newValue)
    }

    fun onPassword2Change(newValue: String) {
        handlePasswordInput(newValue, isPassword2 = true)
    }

    private fun handlePasswordInput(newValue: String, isPassword2: Boolean = false) {
        val state = uiState.value

        var passwordError: String? = null
        if (!state.showLogin) {
            // todo
            if (state.differentPasswords && state.password != state.password2) {
                passwordError = "Passwörter stimmen nicht überein"
            } else if (newValue.length < 6) {
                passwordError = "Passwort ist zu kurz"
                uiState.value = state.copy(differentPasswords = false)
            } else if (!newValue.contains(Regex("\\d"))) {
                passwordError = "Passwort muss eine Zahl enthalten"
                uiState.value = state.copy(differentPasswords = false)
            } else if (!newValue.contains(Regex("[$allowedSpecialCaracters]"))) {
                passwordError = "Passwort muss ein Sonerzeichen enthalten: $allowedSpecialCaracters"
                uiState.value = state.copy(differentPasswords = false)
            } else if (state.password != state.password2) {
                passwordError = "Passwörter stimmen nicht überein"
                uiState.value = state.copy(differentPasswords = true)
            }
        }

        if (isPassword2) {
            uiState.value = state.copy(
                password2 = newValue,
//                passwordError = passwordError,
                password2Error = passwordError
            )
        } else {
            uiState.value = state.copy(
                password = newValue,
                passwordError = passwordError,
//                password2Error = passwordError
            )
        }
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
        val state = uiState.value
        if (state.isLoading) {
            return false
        }

        if (state.showLogin
            && !state.email.isEmpty()
            && !state.password.isEmpty()){
            return true
        }

        if (!state.showLogin
            && !state.email.isEmpty()
            && !state.password.isEmpty()
            && !state.password2.isEmpty()
            && state.emailError == null
            && state.passwordError == null) {
            return true
        }
        return false
    }
}