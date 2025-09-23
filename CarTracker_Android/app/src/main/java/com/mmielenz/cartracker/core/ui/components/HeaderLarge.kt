package com.mmielenz.cartracker.core.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun HeaderLarge(
    text: String,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp, vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        val maxWidth = maxWidth

        // z. B. proportional zur Breite
        val calculatedSize = (maxWidth.value / 10).sp // Teiler anpassen!
        val maxSize = 40.sp  // maximale Größe, die du erlauben willst
        val minSize = 20.sp  // minimale Größe

        val finalSize = when {
            calculatedSize < minSize -> minSize
            calculatedSize > maxSize -> maxSize
            else -> calculatedSize
        }

        Text(
            text = text,
            fontSize = finalSize,
            fontWeight = FontWeight.Bold
        )
    }
}
