package com.mmielenz.cartracker.feature_settings

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mmielenz.cartracker.core.data.AuthManager
import com.mmielenz.cartracker.core.models.Car
import com.mmielenz.cartracker.core.models.FuelType
import com.mmielenz.cartracker.core.network.RetrofitClient
import com.mmielenz.cartracker.core.util.ApiLog
import com.mmielenz.cartracker.core.util.JwtUtils
import com.mmielenz.cartracker.core.util.SnackbarManager
import com.mmielenz.cartracker.core.util.SnackbarType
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

    private fun postCar(car: Car) {
        Log.d("Api", "Start Post Car")
        viewModelScope.launch {
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.postCar(car)
                if (response.isSuccessful) {
                    loadData(reload = true)
                    SnackbarManager.showSuccessfulAdded()
                } else {
                    SnackbarManager.showMessage("Fehler beim Speichern", SnackbarType.Error)
                }
                ApiLog("" + response.body()?.success)
            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
                ApiLog("" + e.message)
            }
            setLoading(false)
        }
    }

    fun onIsAddingCar() {
        uiState.value = uiState.value.copy(
            isAddingCar = true
        )
    }

    fun onDismissAddingCar() {
        uiState.value = uiState.value.copy(
            isAddingCar = false,
            carNameError = null,
            carName = ""
        )
    }

    fun loadData(reload: Boolean = false) {
        viewModelScope.launch {
            setLoading(true)
            try {
                val response = RetrofitClient.apiService.getCars()
                var cars: List<Car> = listOf()
                if (response.isSuccessful) {
                    cars = response.body()?.data!!
                } else {
                    SnackbarManager.showMessage("Autos konnten nicht geladen werden", SnackbarType.Error)
                }

                if (!cars.isEmpty()) {
                    uiState.value = uiState.value.copy(
                        currentCars = cars
                    )
                    if (reload) {
                        SnackbarManager.showMessage("Autos wurden neu geladen", SnackbarType.Info)
                    }
                }

            } catch (e: Exception) {
                SnackbarManager.showNoServerConnection()
                ApiLog("Fehler: ${e.message}")
            } finally {
                setLoading(false)
            }
        }
    }


    fun onCarNameInput(newValue: String) {
        if (newValue.length <= 1) {
            uiState.value = uiState.value.copy(
                carName = newValue,
                carNameError = "Bezeichnung ist zu kurz"
            )
        } else {
            uiState.value = uiState.value.copy(
                carName = newValue,
                carNameError = null
            )
        }

    }

    fun onFuelTypeChange(newValue: String) {
        uiState.value = uiState.value.copy(
            fuelType = newValue
        )
    }

    fun onAddCar() {
        val newEntry = Car(
            name = uiState.value.carName,
            fuelType = if (uiState.value.fuelType == "Benzin") FuelType.PETROL else FuelType.DIESEL,
        )
        postCar(newEntry)
        uiState.value = uiState.value.copy(
            isAddingCar = false,
            carName = "",
            fuelType = uiState.value.fuelTypes[0]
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
