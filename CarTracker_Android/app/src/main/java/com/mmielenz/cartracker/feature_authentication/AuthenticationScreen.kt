package com.mmielenz.cartracker.feature_authentication

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.HeaderLarge
import com.mmielenz.cartracker.core.ui.components.InputTextField
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.core.ui.components.PasswordTextField
import kotlinx.coroutines.flow.collectLatest


@Composable
fun AuthenticationScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthenticationViewModel = viewModel(),
    onLoginSuccess: () -> Unit
) {
    val state = viewModel.uiState.value
    val focusManager = LocalFocusManager.current

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()


    LaunchedEffect(Unit) {
        viewModel.loginSuccessEvent.collectLatest {
            onLoginSuccess()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.errorEvent.collectLatest { errorMessage ->
            snackbarHostState.showSnackbar(message = errorMessage)
        }
    }

    Scaffold(
        snackbarHost = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 100.dp) // <-- Abstand zum Button
            ) {
                SnackbarHost(snackbarHostState)
            }
        }
    ) { contentPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {

            if (state.isLoading) {
                LoadingIndicator()
            }

            Column(
                modifier = modifier
                    .fillMaxSize()
                    .imePadding() // <- Wichtig: schiebt Inhalte nach oben, wenn Keyboard erscheint
                    .padding(horizontal = 20.dp)
                    .padding(top = 30.dp)
                    .pointerInput(Unit) {
                        detectTapGestures(onTap = {
                            focusManager.clearFocus()
                        })
                    },
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // Eingabefelder oben
                Column(
                    modifier = Modifier
                        .weight(1f, fill = true), // <- Nimmt allen verbleibenden Platz ein
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HeaderLarge(state.authenticationText)

                    InputTextField(
                        textValue = state.email,
                        onValueChange = { viewModel.onEmailChange(it) },
                        textLabel = "E-Mail",
                        enabled = !state.isLoading,
                    )

                    PasswordTextField(
                        textValue = state.password,
                        onValueChange = { viewModel.onPasswordChange(it) },
                        textLabel = "Passwort",
                        enabled = !state.isLoading,
                        error = state.passwordError
                    )

                    if (!state.showLogin) {
                        PasswordTextField(
                            textValue = state.password2,
                            onValueChange = { viewModel.onPassword2Change(it) },
                            textLabel = "Passwort wiederholen",
                            enabled = !state.isLoading,
                            error = state.password2Error
                        )
                    }

                    TextButton(
                        onClick = { viewModel.onChangeAuthentication() },
                        enabled = !state.isLoading
                    ) {
                        Text(state.changeAuthenticationText)
                    }
                }

                // Button unten
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp)
                ) {
                    Button(
                        enabled = viewModel.isAuthButtonEnabled(),
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.onAuthenticaion()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    ) {
                        Text(state.authenticationText)
                    }
                }
            }
        }
    }
}
