package com.mmielenz.cartracker.feature_authentication

import androidx.lifecycle.ViewModel
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import android.util.Base64
import androidx.compose.runtime.mutableStateOf
import com.mmielenz.cartracker.feature_fuelReceipt.FuelReceiptUiState

class AuthenticationViewModel : ViewModel() {
    var uiState = mutableStateOf(AuthenticationUiState())
        private set

}