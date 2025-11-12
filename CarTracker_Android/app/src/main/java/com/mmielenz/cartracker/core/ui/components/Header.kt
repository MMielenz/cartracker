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
fun Header(
    text: String,
    modifier: Modifier = Modifier,
    large: Boolean = true,
    contentAlignment: Alignment = Alignment.Center
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp, vertical = (if (large) 20.dp else 0.dp)),
        contentAlignment = contentAlignment,
    ) {
        val maxWidth = maxWidth

        val calculatedSize = (maxWidth.value / 10).sp // Teiler anpassen!

        var maxSize = 40.sp  // maximale Größe, die du erlauben willst
        var minSize = 20.sp  // minimale Größe

        if (!large) {
            maxSize = 25.sp
            minSize = 15.sp
        }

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
