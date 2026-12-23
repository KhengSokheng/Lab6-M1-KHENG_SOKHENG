package com.example.myapplication.data

import com.example.myapplication.model.Expense

object SampleData {
    val sampleExpenses = listOf(
        Expense(
            id = "1",
            amount = 180.00,
            currency = "USD",
            category = "Shopping",
            createdDate = "2026-07-02T00:00:00Z",
            remark = "New sneakers and jacket"
        ),
        Expense(
            id = "2",
            amount = 120.50,
            currency = "USD",
            category = "Food & Dining",
            createdDate = "2026-07-01T00:00:00Z",
            remark = "Dinner with family at Italian Bistro"
        ),
        Expense(
            id = "3",
            amount = 85.00,
            currency = "USD",
            category = "Utilities",
            createdDate = "2026-06-30T00:00:00Z",
            remark = "Monthly Electricity & Internet bill"
        ),
        Expense(
            id = "4",
            amount = 55.00,
            currency = "USD",
            category = "Transportation",
            createdDate = "2026-06-29T00:00:00Z",
            remark = "Gas station refill"
        ),
        Expense(
            id = "5",
            amount = 50.00,
            currency = "USD",
            category = "Health & Fitness",
            createdDate = "2026-06-28T00:00:00Z",
            remark = "Monthly Gym Membership"
        )
    )
}
