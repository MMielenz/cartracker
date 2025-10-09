package com.mmielenz.cartracker.feature_graphs

import com.mmielenz.cartracker.core.models.Receipt

data class GraphsUiState(
    val isLoading: Boolean = true,

    val receipts: List<Receipt> = listOf()
)