package com.mmielenz.cartracker.feature_authentication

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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.InputTextField
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.core.ui.components.PasswordTextField
import kotlinx.coroutines.flow.collectLatest


@Composable
fun AuthenticationScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthenticationViewModel = viewModel(),
    onLoginSuccess: () -> Unit,
    onOneTimeLogin: () -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Header(state.authenticationText)

            InputTextField(
                textValue = state.email,
                onValueChange = { viewModel.onEmailChange(it) },
                textLabel = "E-Mail",
                enabled = !state.isLoading,
                error = state.emailError
            )

            PasswordTextField(
                textValue = state.password,
                onValueChange = { viewModel.onPasswordChange(it) },
                textLabel = "Passwort",
                enabled = !state.isLoading,
                error = state.passwordError,
                keyboardOptions = KeyboardOptions(
                    imeAction = if (state.showLogin) ImeAction.Done else ImeAction.Next
                )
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

        TextButton(
            onClick = { onOneTimeLogin() },
            enabled = !state.isLoading,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 100.dp)
        ) {
            Text(
                "Passwort vergessen?\nHier klicken um das Passwort zurückzusetzen",
                textAlign = TextAlign.Center
            )
        }
    }
}
