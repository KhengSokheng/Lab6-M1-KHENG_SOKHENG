package com.example.myapplication.data

import com.example.myapplication.model.Expense
import java.time.LocalDate

object SampleData {
    val sampleExpenses = listOf(
        Expense(
            id = "1",
            amount = 180.00,
            currency = "USD",
            category = "Shopping",
            date = LocalDate.of(2025, 2, 22),
            remark = "New sneakers and jacket"
        ),
        Expense(
            id = "2",
            amount = 120.50,
            currency = "USD",
            category = "Food & Dining",
            date = LocalDate.of(2025, 2, 21),
            remark = "Dinner with family at Italian Bistro"
        ),
        Expense(
            id = "3",
            amount = 85.00,
            currency = "USD",
            category = "Utilities",
            date = LocalDate.of(2025, 2, 20),
            remark = "Monthly Electricity & Internet bill"
        ),
        Expense(
            id = "4",
            amount = 55.00,
            currency = "USD",
            category = "Transportation",
            date = LocalDate.of(2025, 2, 19),
            remark = "Gas station refill"
        ),
        Expense(
            id = "5",
            amount = 50.00,
            currency = "USD",
            category = "Health & Fitness",
            date = LocalDate.of(2025, 2, 18),
            remark = "Monthly Gym Membership"
        ),
        Expense(
            id = "6",
            amount = 45.20,
            currency = "USD",
            category = "Food & Dining",
            date = LocalDate.of(2025, 2, 17),
            remark = "Weekly supermarket groceries"
        ),
        Expense(
            id = "7",
            amount = 40.00,
            currency = "USD",
            category = "Entertainment",
            date = LocalDate.of(2025, 2, 16),
            remark = "Cinema movie tickets & popcorn"
        ),
        Expense(
            id = "8",
            amount = 35.00,
            currency = "USD",
            category = "Transportation",
            date = LocalDate.of(2025, 2, 15),
            remark = "Taxi ride to airport"
        ),
        Expense(
            id = "9",
            amount = 15.00,
            currency = "USD",
            category = "Food & Dining",
            date = LocalDate.of(2025, 2, 14),
            remark = "Morning coffee & pastry"
        )
    )
}
