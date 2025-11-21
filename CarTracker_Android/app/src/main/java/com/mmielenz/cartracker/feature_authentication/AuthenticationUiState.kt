package com.mmielenz.cartracker.feature_authentication


data class AuthenticationUiState(
    val isLoading: Boolean = false,

    val showLogin: Boolean = true,
    val authenticationText: String = "Login",
    val changeAuthenticationText: String = "Noch kein Account? Hier klicken zum Registrieren",

    val email: String = "",
    val emailError: String? = null,

    val password: String = "",
    val passwordError: String? = null,
    val password2: String = "",
    val password2Error: String? = null,
    val differentPasswords: Boolean = false
)