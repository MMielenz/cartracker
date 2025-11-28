package com.mmielenz.cartracker.feature_graphs


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.core.ui.theme.LightGray
import com.mmielenz.cartracker.feature_graphs.horizontalPages.FuelReceiptsPage
import com.mmielenz.cartracker.feature_graphs.horizontalPages.FuelReceiptsPriceChartPage

@Composable
fun GraphsScreen(
    modifier: Modifier = Modifier,
    viewModel: GraphsViewModel = viewModel(),
) {
    val state = viewModel.uiState.value

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }


    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        if (state.isLoading) {
            LoadingIndicator()
        }


        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 15.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Header("Statistiken")


            val pages: List<@Composable () -> Unit> = listOf(
                {
                    FuelReceiptsPage(
                        receipts = state.filteredReceipts,
                        selectedCar = state.car,
                        cars = state.cars,
                        onCarChange = { viewModel.onCarChange(it) },
                        enabled = !state.isLoading
                        )
                },
                { FuelReceiptsPriceChartPage() },
            )
            val pagerState = rememberPagerState(
                pageCount = { pages.size })

            HorizontalPager(
                state = pagerState,
                beyondViewportPageCount = 1,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                pages[page]()
            }

            Row(
                Modifier
                    .wrapContentHeight()
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(pagerState.pageCount) { iteration ->
                    val color =
                        if (pagerState.currentPage == iteration) MaterialTheme.colorScheme.onSurface else LightGray
                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .clip(shape = RoundedCornerShape(4.dp))
                            .background(color)
                            .height(5.dp)
                            .width(40.dp)
                    )
                }

            }
        }
    }
}