package com.mmielenz.cartracker.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.mmielenz.cartracker.core.ui.theme.Gray

@Composable
fun LoadingIndicator(

) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Gray.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}