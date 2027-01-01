package fr.saveursparmentier.atelier.features.stock.model.repository

import fr.saveursparmentier.atelier.features.stock.model.Stock
import kotlinx.coroutines.flow.Flow


interface StockRepository {
    fun observeStocks(): Flow<List<Stock>>

}