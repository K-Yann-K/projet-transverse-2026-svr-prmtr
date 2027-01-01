package fr.saveursparmentier.atelier.features.stock.model

import java.time.Instant

enum class StockUnit { Kg, Litre, Piece }

enum class SensorStatus { Ok, Silent, NoSensor }

data class Stock(
    val articleId: String,
    val name: String,
    val quantity: Double,
    val unit: StockUnit,
    val alertThreshold: Double?,
    val sensorStatus: SensorStatus,
    val measuredAt: Instant,

) {
    val isBelowThreshold: Boolean
        get() = alertThreshold != null && quantity < alertThreshold
}