package com.example.myapplication.model

import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

/**
 * Data class representing an Expense item.
 * Compatible with the Lab 6 Expense REST API.
 *
 * @property id Unique identifier for the expense (UUID string)
 * @property amount The monetary value of the expense
 * @property currency Currency code or symbol ("USD" or "KHR")
 * @property category Category of the expense (e.g., Food, Transportation, Shopping)
 * @property remark Optional nullable note or description for the expense
 * @property createdDate ISO-8601 formatted timestamp string (e.g., "2026-07-02T00:00:00Z")
 */
@Serializable
data class Expense(
    val id: String = UUID.randomUUID().toString(),
    val amount: Double,
    val currency: String = "USD",
    val category: String,
    val remark: String? = null,
    val createdDate: String = OffsetDateTime.now().toString(),
) {
    /**
     * Helper getter to parse createdDate into a LocalDate for UI display.
     */
    val date: LocalDate
        get() {
            return try {
                OffsetDateTime.parse(createdDate).toLocalDate()
            } catch (e: Exception) {
                try {
                    LocalDate.parse(createdDate.take(10))
                } catch (ex: Exception) {
                    LocalDate.now()
                }
            }
        }
}
