package com.mmielenz.cartracker.feature_graphs.horizontalPages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mmielenz.cartracker.core.ui.components.Header

@Composable
fun HorizontalPage(
    header: String,
    content: @Composable (RowScope.() -> Unit)
) {
    Column {
        Header(text =  header, modifier = Modifier.padding(bottom = 20.dp), large = false)
        Row(content = content)
    }
}