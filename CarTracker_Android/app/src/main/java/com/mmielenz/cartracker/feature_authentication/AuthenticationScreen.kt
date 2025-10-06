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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.HeaderLarge
import com.mmielenz.cartracker.core.ui.components.InputTextField
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import kotlinx.coroutines.flow.collectLatest


@Composable
fun AuthenticationScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthenticationViewModel = viewModel(),
    onLoginSuccess: () -> Unit
) {
    val state = viewModel.uiState.value
    val focusManager = LocalFocusManager.current

    Box(modifier = Modifier.fillMaxSize()) {

        if (state.isLoading) {
            LoadingIndicator()
        }

        LaunchedEffect(Unit) {
            viewModel.loginSuccessEvent.collectLatest {
                onLoginSuccess()
            }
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
                HeaderLarge(state.headerText)

                InputTextField(
                    textValue = state.email,
                    onValueChange = { viewModel.onEmailChange(it) },
                    textLabel = "E-Mail",
                )

                InputTextField(
                    textValue = state.password,
                    onValueChange = { viewModel.onPasswordChange(it) },
                    textLabel = "Passwort",
                )

                if (!state.showLogin) {
                    InputTextField(
                        textValue = state.password2,
                        onValueChange = { viewModel.onPassword2Change(it) },
                        textLabel = "Passwort wiederholen",
                    )
                }

                TextButton(
                    onClick = { viewModel.onChangeAuthentication() }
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
                    onClick = {
                        focusManager.clearFocus()
                        viewModel.onAuthenticaion()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text(state.headerText)
                }
            }
        }
    }
}
