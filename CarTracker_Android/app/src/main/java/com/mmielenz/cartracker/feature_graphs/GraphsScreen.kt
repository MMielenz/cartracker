package com.mmielenz.cartracker.feature_graphs


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mmielenz.cartracker.core.ui.components.Header
import com.mmielenz.cartracker.core.ui.components.LoadingIndicator
import com.mmielenz.cartracker.feature_graphs.horizontalPages.FuelReceiptsPage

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

            // This setup allows multiple pages for the future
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
        }
    }
}