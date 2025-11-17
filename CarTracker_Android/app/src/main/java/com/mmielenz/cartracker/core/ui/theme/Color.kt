package com.mmielenz.cartracker.core.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Black = Color(red = 37, green = 37, blue = 37, alpha = 255)
val Gray = Color(red = 56, green = 56, blue = 56, alpha = 255)
val LightGray = Color(red = 115, green = 115, blue = 115, alpha = 255)

val White = Color(red = 255, green = 255, blue = 255, alpha = 255)
val White2 = Color(red = 227, green = 227, blue = 227, alpha = 255)
val LightBlue = Color(red = 32, green = 145, blue = 234, alpha = 255)

val LightGreen = Color(red = 3, green = 236, blue = 37, alpha = 255)
val DarkGreen = Color(red = 0, green = 108, blue = 19, alpha = 255)
val Red = Color.Red

val DarkColors = darkColorScheme(
    primary = LightBlue,            // Buttons, aktive Elemente
    onPrimary = White,              // Text auf Buttons
    primaryContainer = White,       // Container z. B. für TextFields
    onPrimaryContainer = White,

    secondary = LightBlue,          // zweite Akzentfarbe
    onSecondary = White,

    background = Black,             // App-Hintergrund
    onBackground = White,       // Standard-Text

    surface = Gray,                // Cards, BottomNav
    onSurface = White,          // Text/Icons auf surface

    surfaceVariant = LightBlue,// abgesetzte Oberflächen
    onSurfaceVariant = White,

    outline = White,            // Rahmen von TextFields, OutlinedButton
    outlineVariant = LightBlue
)

val LightColors = lightColorScheme(
    primary = LightBlue,            // Buttons, aktive Elemente
    onPrimary = Black,              // Text auf Buttons
    primaryContainer = Black,       // Container z. B. für TextFields
    onPrimaryContainer = Black,

    secondary = LightBlue,          // zweite Akzentfarbe
    onSecondary = Black,

    background = White,             // App-Hintergrund
    onBackground = Black,       // Standard-Text

    surface = White2,                // Cards, BottomNav
    onSurface = Black,          // Text/Icons auf surface

    surfaceVariant = LightBlue,// abgesetzte Oberflächen
    onSurfaceVariant = Black,

    outline = Black,            // Rahmen von TextFields, OutlinedButton
    outlineVariant = LightBlue
)

