package com.mmielenz.cartracker.feature_oneTimeLogin

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.models.OneTimeUserCredentials
import com.mmielenz.cartracker.core.models.UserCredentials
import com.mmielenz.cartracker.core.models.UserEMail
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.SnackbarManager
import com.mmielenz.cartracker.core.util.SnackbarType
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class OneTimeLoginViewModel(application: Application) : AndroidViewModel(application) {
    var uiState = mutableStateOf(OneTimeLoginUiState())
        private set

    private val _loginSuccessEvent = MutableSharedFlow<Unit>()
    val loginSuccessEvent = _loginSuccessEvent.asSharedFlow()
    private val authManager = AuthManager(application.applicationContext)
    val mailRegex = Regex("^.+@.+\\..+$")

    val initValues = uiState.value
    val allowedSpecialCaracters = "!§$%&/()=?_.€<>|"


    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }


    fun subHeadingText(): String {
        if (!uiState.value.hasOneTimePassword && !uiState.value.isOnetimePasswordValid) {
            return "Geben Sie Ihre E-Mail ein:"
        } else if (uiState.value.hasOneTimePassword && !uiState.value.isOnetimePasswordValid) {
            return "Eingabe Einmalpasswort"
        } else {
            return "Neues Passswort festlegen"
        }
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

    fun onOneTimePasswordChange(newValue: String) {
        var passwordError: String? = null
        if (newValue.length < 12) {
            passwordError = "Das Einmalpasswort ist 12 Zeichen lang"
        }

        uiState.value = uiState.value.copy(
            oneTimePassword = newValue,
            oneTimePasswordError = passwordError
        )
    }

    fun onPasswordChange(newValue: String) {
        var passwordError: String? = null
        if (newValue.length < 8) {
            passwordError = "Passwort ist zu kurz"
        } else if (!newValue.contains(Regex("\\d"))) {
            passwordError = "Passwort muss eine Zahl enthalten"
        } else if (!newValue.contains(Regex("[a-z]"))
            || !newValue.contains(Regex("[A-Z]"))
        ) {
            passwordError = "Passwort muss einen Groß- und Kleinbuchstaben enthalten"
        }

        uiState.value = uiState.value.copy(
            password = newValue,
            passwordError = passwordError,
        )
    }

    fun onPassword2Change(newValue: String) {
        var passwordError: String? = null
        if (newValue != uiState.value.password) {
            passwordError = "Passwörter stimmen nicht überein"
        }

        uiState.value = uiState.value.copy(
            password2 = newValue,
            password2Error = passwordError
        )
    }


    private fun clearPasswords() {
        uiState.value = uiState.value.copy(
            password = "",
            passwordError = null,
            password2 = "",
            password2Error = null,
        )
    }

    fun onGetOneTimePassword() {
        val inputMail = uiState.value.email
        val email = UserEMail(inputMail)

        viewModelScope.launch {
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.createOneTimeLogin(
                    email
                )
                if (response.isSuccessful) {
                    uiState.value = uiState.value.copy(
                        hasOneTimePassword = true,
                    )
                    SnackbarManager.showMessage(
                        "Eimalpasswort wurde erfolgreich per Mail zugeschickt",
                        SnackbarType.Info
                    )
                } else {
                    when (response.code()) {
                        401 -> SnackbarManager.showMessage(
                            message = "Für diese Mail gibt es keinen Account",
                            SnackbarType.Error
                        )

                        500 -> SnackbarManager.showMessage(
                            message = "Serverfehler, bitte später erneut versuchen",
                            SnackbarType.Error
                        )

                        else -> SnackbarManager.showMessage(
                            message = "Fehler beim Erstellen des Einmalpassworts (${response.code()})",
                            SnackbarType.Error
                        )
                    }
                }
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
            } finally {
                setLoading(false)
            }
        }
    }

    fun onHasAlreadyOneTimePassword() {
        uiState.value = uiState.value.copy(
            hasOneTimePassword = true
        )
    }

    fun onVerifyOneTimePassword() {
        val credentials = OneTimeUserCredentials(
            uiState.value.email,
            uiState.value.oneTimePassword
        )
        viewModelScope.launch {
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.oneTimeLogin(
                    credentials
                )
                if (response.isSuccessful) {
                    val token = response.body()?.data?.token
                    if (token == null) {
                        SnackbarManager.showMessage(
                            message = "Fehler mit der Authentifiezierung",
                            SnackbarType.Error
                        )
                    } else {
                        uiState.value = uiState.value.copy(
                            isOnetimePasswordValid = true,
                            token = token
                        )
                    }
                } else {
                    when (response.code()) {
                        401 -> SnackbarManager.showMessage(
                            message = "User gibt es nicht oder Eimalpasswort stimmt nicht",
                            SnackbarType.Error
                        )

                        500 -> SnackbarManager.showMessage(
                            message = "Serverfehler, bitte später erneut versuchen",
                            SnackbarType.Error
                        )

                        else -> SnackbarManager.showMessage(
                            message = "Fehler beim Verifzieren des Einmalpassworts (${response.code()})",
                            SnackbarType.Error
                        )
                    }
                }
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
            } finally {
                setLoading(false)
            }
        }
    }

    fun onSetNewPassword() {
        val credentials = UserCredentials(uiState.value.email, uiState.value.password)

        viewModelScope.launch {
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.setNewPassword(
                    "Bearer ${uiState.value.token}",
                    credentials
                )
                if (response.isSuccessful) {
                    val token = response.body()?.data?.token
                    if (token != null) {
                        SnackbarManager.showMessage(
                            "Speichern erfolgreich",
                            SnackbarType.Info
                        )
                        authManager.saveToken(token)
                        _loginSuccessEvent.emit(Unit)
                    } else {
                        SnackbarManager.showMessage(
                            "Speichern fehlgeschlagen",
                            SnackbarType.Error
                        )
                    }
                } else {
                    ApiLog("Kein Token erhalten")
                    when (response.code()) {
                        401 -> SnackbarManager.showMessage(
                            message = "Ungültige Daten",
                            SnackbarType.Error
                        )

                        500 -> SnackbarManager.showMessage(
                            message = "Serverfehler, bitte später erneut versuchen",
                            SnackbarType.Error
                        )

                        else -> SnackbarManager.showMessage(
                            message = "Fehler: ${response.body()?.message} (${response.code()})",
                            SnackbarType.Error
                        )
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

    fun isGetOneTimePasswordEnabled(): Boolean {
        val state = uiState.value
        if (state.isLoading) {
            return false
        }

        if (!state.email.isEmpty()
            && state.emailError == null
        ) {
            return true
        }
        return false
    }
}