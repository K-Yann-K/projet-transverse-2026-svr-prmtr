package fr.saveursparmentier.atelier.features.stock.model

import org.junit.Assert.assertEquals
import fr.saveursparmentier.atelier.features.stock.model.repository.FakeStockRepository
import org.junit.Test
import java.time.Instant
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.flow.first

class FakeStockRepositoryTest {

    @Test
    fun `le faux depot couvre les trois cas`() = runTest {
        val stocks = FakeStockRepository().observeStocks().first()

        assertEquals(3, stocks.size)
        assertEquals(1, stocks.count { it.isBelowThreshold })
        assertEquals(1, stocks.count { it.sensorStatus == SensorStatus.Silent })
    }
}