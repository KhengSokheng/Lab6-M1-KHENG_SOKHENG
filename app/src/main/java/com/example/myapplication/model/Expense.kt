package com.example.myapplication.model

import java.time.LocalDate
import java.util.UUID

/**
 * Data class representing an Expense item.
 *
 * @property id Unique identifier for the expense
 * @property amount The monetary value of the expense
 * @property currency Currency code or symbol (default: "USD")
 * @property category Category of the expense (e.g., Food, Transportation, Shopping)
 * @property date Date of when the expense occurred (LocalDate)
 * @property remark Optional nullable note or description for the expense
 */
data class Expense(
    val id: String = UUID.randomUUID().toString(),
    val amount: Double,
    val currency: String = "USD",
    val category: String,
    val date: LocalDate,
    val remark: String? = null
)
