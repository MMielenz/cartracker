package com.mmielenz.cartracker.feature_authentication


data class AuthenticationUiState(
    val isLoading: Boolean = false,

    val showLogin: Boolean = true,
    val authenticationText: String = "Login",
    val changeAuthenticationText: String = "Noch kein Account? Hier klicken zum Registrieren",

    val email: String = "",
    val password: String = "",
    val password2: String = ""
)