package com.example.myapplication.model

/**
 * Data class representing an Expense item.
 *
 * @property id Unique identifier for the expense
 * @property amount The monetary value of the expense
 * @property currency Currency symbol or code (default: "$")
 * @property category Category of the expense (e.g., Food, Transportation, Shopping)
 * @property date Date string of when the expense occurred (e.g., "Feb 20, 2025")
 * @property remark Optional nullable note or description for the expense
 */
data class Expense(
    val id: String,
    val amount: Double,
    val currency: String = "$",
    val category: String,
    val date: String,
    val remark: String? = null
)
