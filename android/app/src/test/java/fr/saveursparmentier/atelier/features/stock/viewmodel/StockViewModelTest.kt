package fr.saveursparmentier.atelier.features.stock.viewmodel

import fr.saveursparmentier.atelier.features.stock.model.repository.FakeStockRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse

@OptIn(ExperimentalCoroutinesApi::class)
class StockViewModelTest {

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `charge les stocks, les alertes en premier`() = runTest {
        val state = StockViewModel(FakeStockRepository()).state.first { !it.isLoading }

        assertEquals(3, state.stocks.size)
        assertTrue(state.stocks.first().isBelowThreshold)
        assertFalse(state.hasError)
    }
}