package com.mmielenz.cartracker.core.models

data class UserCredentials (
    val email: String,
    val password: String
)

data class OneTimeUserCredentials (
    val email: String,
    val oneTimePassword: String
)