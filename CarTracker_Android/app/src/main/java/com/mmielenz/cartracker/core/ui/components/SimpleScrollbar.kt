package com.mmielenz.cartracker.core.ui.components

import android.annotation.SuppressLint
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mmielenz.cartracker.core.ui.theme.LightGray


@SuppressLint("FrequentlyChangingValue")
@Composable
fun SimpleScrollbar(
    listState: LazyListState,
    modifier: Modifier = Modifier,
    scrollbarColor: Color = MaterialTheme.colorScheme.onSurface,
    scrollbarMinHeight: Dp = 24.dp,
    scrollbarCornerRadius: Dp = 4.dp
) {
    var containerHeightPx by remember { mutableFloatStateOf(0f) }
    val density = LocalDensity.current

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(scrollbarCornerRadius))
            .background(LightGray)
            .onGloballyPositioned { coordinates ->
                containerHeightPx = coordinates.size.height.toFloat()
            }
    ) {
        if (containerHeightPx > 0) {
            val totalItems = listState.layoutInfo.totalItemsCount
            val visibleItems = listState.layoutInfo.visibleItemsInfo.size
            val firstVisible = listState.firstVisibleItemIndex
            val offsetInFirstVisible = listState.firstVisibleItemScrollOffset.toFloat()

            val targetScrollbarHeightPx: Float
            val targetScrollbarOffsetPx: Float

            if (totalItems > 0 && visibleItems > 0) {
                val proportionVisible = visibleItems.toFloat() / totalItems
                val scrollProgress = (firstVisible + offsetInFirstVisible / 1000f) / totalItems

                targetScrollbarHeightPx = (containerHeightPx * proportionVisible)
                    .coerceAtLeast(with(density) { scrollbarMinHeight.toPx() })
                targetScrollbarOffsetPx = (containerHeightPx * scrollProgress)
                    .coerceIn(0f, containerHeightPx - targetScrollbarHeightPx)
            } else {
                targetScrollbarHeightPx = containerHeightPx
                targetScrollbarOffsetPx = 0f
            }

            // animation of the values
            val scrollbarHeightPx by animateFloatAsState(targetScrollbarHeightPx)
            val scrollbarOffsetPx by animateFloatAsState(targetScrollbarOffsetPx)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(with(density) { scrollbarHeightPx.toDp() })
                    .offset(y = with(density) { scrollbarOffsetPx.toDp() })
                    .background(scrollbarColor, RoundedCornerShape(scrollbarCornerRadius))
            )
        }
    }
}