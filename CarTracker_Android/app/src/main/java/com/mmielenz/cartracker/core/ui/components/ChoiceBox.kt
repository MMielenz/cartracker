package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize


@Composable
fun <T> ChoiceBox(
    value: T?,
    items: List<T>,
    onAction: (T) -> Unit,
    labelText: String,
    icon: ImageVector,
    iconDescription: String,
    enabled: Boolean
) {
    var expanded by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    var textFieldSize by remember { mutableStateOf(Size.Zero) }
    val density = LocalDensity.current

    Box {
        OutlinedTextField(
            value = value?.toString() ?: "Kein Auto vorhanden",
            onValueChange = { },
            modifier = Modifier
                .fillMaxWidth()
                .onGloballyPositioned { coordinates ->
                    textFieldSize = coordinates.size.toSize()
                },
            label = { Text(labelText) },
            singleLine = true,
            readOnly = true,
            enabled = enabled,
            trailingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = iconDescription
                )
            },
//            // Klick abfangen
            interactionSource = remember { MutableInteractionSource() }.also { source ->
                LaunchedEffect(source) {
                    source.interactions.collect { interaction ->
                        if (interaction is PressInteraction.Release) {
                            if (items.isEmpty()) {
                                showDialog = true
                            } else {
                                expanded = !expanded
                            }
                        }
                    }
                }
            }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.width(with(density) { textFieldSize.width.toDp() }),
        ) {
            items.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.toString()) },
                    onClick = {
                        onAction(option)
                        expanded = false
                    }
                )
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    Text(
                        "OK",
                        modifier = Modifier
                            .padding(16.dp)
                            .clickable { showDialog = false }
                    )
                },
                title = { Text("Keine Autos vorhanden") },
                text = { Text("Bitte legen Sie zuerst ein Auto an, bevor Sie hier eine Auswahl treffen können.\nGehen Sie dafür in den Menüpunkt 'Einstellungen'.") }
            )
        }
    }
}