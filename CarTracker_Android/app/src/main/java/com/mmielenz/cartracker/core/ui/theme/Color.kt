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
    primary = LightBlue,            // buttons, active elements
    onPrimary = White,              // text on buttons
    primaryContainer = White,       // containers for example for TextFields
    onPrimaryContainer = White,

    secondary = LightBlue,          // second color
    onSecondary = White,

    background = Black,             // app background
    onBackground = White,       // default text

    surface = Gray,                // Cards, BottomNav
    onSurface = White,          // Text/Icons on the surface

    surfaceVariant = LightBlue,
    onSurfaceVariant = White,

    outline = White,            // outline of TextFields, OutlinedButton
    outlineVariant = LightBlue
)

val LightColors = lightColorScheme(
    primary = LightBlue,
    onPrimary = Black,
    primaryContainer = Black,
    onPrimaryContainer = Black,

    secondary = LightBlue,
    onSecondary = Black,

    background = White,
    onBackground = Black,

    surface = White2,
    onSurface = Black,

    surfaceVariant = LightBlue,
    onSurfaceVariant = Black,

    outline = Black,
    outlineVariant = LightBlue
)

