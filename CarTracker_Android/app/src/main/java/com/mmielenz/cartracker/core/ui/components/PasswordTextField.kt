package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

//@Composable
//fun PasswordTextField() {
//    val state = remember { TextFieldState() }
//    var showPassword by remember { mutableStateOf(false) }
//    BasicSecureTextField(
//        state = state,
//        textObfuscationMode =
//            if (showPassword) {
//                TextObfuscationMode.Visible
//            } else {
//                TextObfuscationMode.RevealLastTyped
//            },
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(6.dp)
//            .border(1.dp, Color.LightGray, RoundedCornerShape(6.dp))
//            .padding(6.dp),
//        decorator = { innerTextField ->
//            Box(modifier = Modifier.fillMaxWidth()) {
//                Box(
//                    modifier = Modifier
//                        .align(Alignment.CenterStart)
//                        .padding(start = 16.dp, end = 48.dp)
//                ) {
//                    innerTextField()
//                }
//                Icon(
//                    if (showPassword) {
//                        Icons.Filled.Visibility
//                    } else {
//                        Icons.Filled.VisibilityOff
//                    },
//                    contentDescription = "Toggle password visibility",
//                    modifier = Modifier
//                        .align(Alignment.CenterEnd)
//                        .requiredSize(48.dp)
//                        .padding(16.dp)
//                        .clickable { showPassword = !showPassword }
//                )
//            }
//        }
//    )
//}

@Composable
fun PasswordTextField(
    textValue: String,
    onValueChange: (String) -> Unit,
    textLabel: String = "Passwort",
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    error: String? = null,
    enabled: Boolean = true
) {
    var showPassword by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = textValue,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        label = { Text(textLabel) },
        keyboardOptions = keyboardOptions,
        isError = error != null,
        enabled = enabled,
        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            val icon = if (showPassword) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
            val description = if (showPassword) "Passwort verbergen" else "Passwort anzeigen"

            Icon(
                imageVector = icon,
                contentDescription = description,
                modifier = Modifier.clickable { showPassword = !showPassword }
            )
        }
    )

    if (error != null) {
        Text(
            text = error,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall
        )
    }
}