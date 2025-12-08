package com.mmielenz.cartracker.feature_oneTimeLogin

data class OneTimeLoginUiState(
    val isLoading: Boolean = false,

    val hasOneTimePassword: Boolean = false,
    val isOnetimePasswordValid: Boolean = false,

    val email: String = "",
    val emailError: String? = null,

    val oneTimePassword: String = "",
    val oneTimePasswordError: String? = null,

    val token: String = "",

    val password: String = "",
    val passwordError: String? = null,
    val password2: String = "",
    val password2Error: String? = null,
)