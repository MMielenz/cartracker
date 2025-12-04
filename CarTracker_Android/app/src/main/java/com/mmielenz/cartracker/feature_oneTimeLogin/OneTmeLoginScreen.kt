package com.mmielenz.cartracker.feature_oneTimeLogin

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.InputTextField
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.core.ui.components.PasswordTextField
import kotlinx.coroutines.flow.collectLatest


@Composable
fun OneTimeLoginScreen(
    modifier: Modifier = Modifier,
    viewModel: OneTimeLoginViewModel = viewModel(),
    onLoginSuccess: () -> Unit
) {
    val state = viewModel.uiState.value
    val focusManager = LocalFocusManager.current


    LaunchedEffect(Unit) {
        viewModel.loginSuccessEvent.collectLatest {
            onLoginSuccess()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        if (state.isLoading) {
            LoadingIndicator()
        }

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = 30.dp)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = {
                        focusManager.clearFocus()
                    })
                },
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Header("Passwort zurücksetzen")
            Header(
                text = "Geben Sie Ihre E-Mail ein:",
                large = false,
                contentAlignment = Alignment.CenterStart
            )

            InputTextField(
                textValue = state.email,
                onValueChange = { viewModel.onEmailChange(it) },
                textLabel = "E-Mail",
                enabled = !state.isLoading,
                error = state.emailError
            )

            Button(
                enabled = viewModel.isGetOneTimePasswordEnabled(),
                onClick = {
                    focusManager.clearFocus()
                    viewModel.onGetOneTimePassword()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Text("Eimalpasswort anfordern")
            }


            if (state.hasOneTimePassword) {
                PasswordTextField(
                    textValue = state.oneTimePassword,
                    onValueChange = { viewModel.onOneTimePasswordChange(it) },
                    textLabel = "Einmalpasswort",
                    enabled = !state.isLoading,
                    error = state.oneTimePasswordError,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    )
                )

                Button(
                    enabled = state.oneTimePasswordError == null,
                    onClick = {
                        focusManager.clearFocus()
                        viewModel.onVerifyOneTimePassword()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text("Eimalpasswort prüfen")
                }


                if (state.isOnetimePasswordValid) {
                    PasswordTextField(
                        textValue = state.password,
                        onValueChange = { viewModel.onPasswordChange(it) },
                        textLabel = "Passwort",
                        enabled = !state.isLoading,
                        error = state.passwordError,
                        keyboardOptions = KeyboardOptions(
                            imeAction =  ImeAction.Done
                        )
                    )

                    PasswordTextField(
                        textValue = state.password2,
                        onValueChange = { viewModel.onPassword2Change(it) },
                        textLabel = "Passwort wiederholen",
                        enabled = !state.isLoading,
                        error = state.password2Error
                    )

                    Button(
                        enabled = viewModel.isGetOneTimePasswordEnabled(),
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.onGetOneTimePassword()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                    ) {
                        Text("Neues Passwort speichern")
                    }
                }
            }
        }
    }
}
