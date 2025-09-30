package com.mmielenz.cartracker.feature_authentication


data class AuthenticationUiState(
    val headerText: String = "Login",
    val email: String = "",
    val password: String = "",
    val password2: String = ""
)