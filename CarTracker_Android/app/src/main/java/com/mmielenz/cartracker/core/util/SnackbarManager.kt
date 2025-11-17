package com.mmielenz.cartracker.core.util

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

enum class SnackbarType {
    Success,
    Error,
    Info,
}

@Serializable
data class SnackbarMessage(
    val message: String,
    val type: SnackbarType = SnackbarType.Success
)

object SnackbarManager {
    private val _messages = MutableSharedFlow<SnackbarMessage>()
    val messages = _messages.asSharedFlow()

    suspend fun showMessage(
        message: String,
        type: SnackbarType = SnackbarType.Success
    ) {
        _messages.emit(SnackbarMessage(message, type))
    }

    suspend fun showNoServerConnection() {
        showMessage("Keine Verbindung zum Server", SnackbarType.Error)
    }

    suspend fun showSuccessfulAdded() {
        showMessage("Erfolgreich gespeichert")
    }
}

object SnackbarMessageSerializer {
    private val json = Json

    fun toString(message: SnackbarMessage): String {
        return json.encodeToString(SnackbarMessage.serializer(), message)
    }

    fun fromString(raw: String): SnackbarMessage {
        return try {
            json.decodeFromString(SnackbarMessage.serializer(), raw)
        } catch (e: Exception) {
            SnackbarMessage(raw, SnackbarType.Success)
        }
    }
}
