package fr.saveursparmentier.atelier.features.stock.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import fr.saveursparmentier.atelier.features.stock.model.repository.StockRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class StockViewModel @Inject constructor(
    repository: StockRepository,
) : ViewModel() {

    val state: StateFlow<StockUiState> = repository.observeStocks()
        .map { stocks ->
            StockUiState( isLoading = false, stocks.sortedByDescending { it.isBelowThreshold })
        }
        .catch { emit(StockUiState(isLoading = false, hasError = true)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StockUiState())
}