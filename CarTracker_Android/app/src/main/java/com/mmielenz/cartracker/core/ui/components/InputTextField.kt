package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.intl.LocaleList
import java.util.Locale as JavaLocale

@Composable
fun InputTextField(
    textValue: String,
    onValueChange: (String) -> Unit,
    textLabel: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    error: String? = null,
    enabled: Boolean = true,
    isLastField: Boolean = false
) {
    val focusManager = LocalFocusManager.current

    val javaLocale = JavaLocale.getDefault()
    val localeTag = javaLocale.toLanguageTag() // for example: "de-DE" or "en-US"
    val composeLocale = Locale(localeTag)
    val localeList = LocaleList(composeLocale)

    OutlinedTextField(
        value = textValue,
        onValueChange = { onValueChange(it) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        label = { Text(textLabel) },
        keyboardOptions = keyboardOptions.copy(
            hintLocales = localeList,
            imeAction = if (isLastField) ImeAction.Done else ImeAction.Next
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                if (!isLastField) {
                    focusManager.moveFocus(FocusDirection.Down)
                }
            },
            onDone = {
                if (isLastField) {
                    focusManager.clearFocus()
                }
            }
        ),
        isError = error != null,
        enabled = enabled,
    )

    if (error != null) {
        Text(
            text = error,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
