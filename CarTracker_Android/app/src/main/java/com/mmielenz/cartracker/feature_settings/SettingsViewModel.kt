package com.mmielenz.cartracker.feature_settings

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.util.JwtUtils
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val authManager = AuthManager(application.applicationContext)

    var uiState =
        mutableStateOf(
            SettingsUiState(
                email = JwtUtils.getEmailFromToken(authManager.getToken()).toString()
            )
        )
        private set

    private val _logOutEvent = MutableSharedFlow<Unit>()
    val logOutEvent = _logOutEvent.asSharedFlow()

    private fun setLoading(loading: Boolean) {
        uiState.value = uiState.value.copy(isLoading = loading)
    }


    fun onIsAddingCar() {
        uiState.value = uiState.value.copy(
            isAddingCar = true
        )
    }

    fun onCarNameInput(newValue: String) {
        uiState.value = uiState.value.copy(
            carName = newValue
        )
    }

    fun onFuelTypeChange(newValue: String) {
        uiState.value = uiState.value.copy(
            fuelType = newValue
        )
    }

    fun onAddCar() {
        uiState.value = uiState.value.copy(
            isAddingCar = false
        )
    }

    fun onLogOut() {
        viewModelScope.launch {
            setLoading(true)
            authManager.clearToken()
            _logOutEvent.emit(Unit)
            setLoading(false)
        }
    }


}
