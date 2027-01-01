package fr.saveursparmentier.atelier.features.stock.model

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant

class StockTest {

    private fun stock(quantity: Double, threshold: Double?) = Stock(
        articleId = "ART-FARINE-T65",
        name = "Farine T65",
        quantity = quantity,
        unit = StockUnit.Kg,
        alertThreshold = threshold,
        sensorStatus = SensorStatus.Ok,
        measuredAt = Instant.parse("2026-12-08T09:15:00Z"),
    )

    @Test
    fun `sous le seuil`() = assertTrue(stock(10.0, 25.0).isBelowThreshold)

    @Test
    fun `au seuil exact, pas d'alerte`() = assertFalse(stock(25.0, 25.0).isBelowThreshold)

    @Test
    fun `sans seuil, pas d'alerte`() = assertFalse(stock(0.0, null).isBelowThreshold)
}