package fr.saveursparmentier.atelier.features.stock.model.repository

import fr.saveursparmentier.atelier.features.stock.model.SensorStatus
import fr.saveursparmentier.atelier.features.stock.model.Stock
import fr.saveursparmentier.atelier.features.stock.model.StockUnit
import javax.inject.Inject
import kotlinx.coroutines.flow.flowOf
import java.time.Instant

class FakeStockRepository @Inject constructor() : StockRepository {

    private val stocks = listOf(
        Stock("ART-FARINE-T65", "Farine T65", 42.5, StockUnit.Kg, 25.0, SensorStatus.Ok, Instant.now()),
        Stock("sucre-555","sucre 555g", 500.0, StockUnit.Kg, 600.0, SensorStatus.Ok, Instant.now()),
        Stock("oeuf-010","oeuf de qualiteyyy", 10.0, StockUnit.Piece, null, SensorStatus.Silent, Instant.now())

    )

    override fun observeStocks() = flowOf(stocks) // TODO 3 : un Flow qui émet la liste, avec flowOf(...)
}