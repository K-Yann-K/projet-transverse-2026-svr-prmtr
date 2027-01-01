package fr.saveursparmentier.atelier.features.stock.viewmodel

import fr.saveursparmentier.atelier.features.stock.model.Stock

// StockUiState.kt
data class StockUiState(
    val isLoading: Boolean = true,
    val stocks: List<Stock> = emptyList(),
    val hasError: Boolean = false

)