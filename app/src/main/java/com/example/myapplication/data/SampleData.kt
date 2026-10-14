package com.example.myapplication.data

import com.example.myapplication.model.Expense

object SampleData {
    val sampleExpenses = listOf(
        Expense(
            id = "1",
            amount = 180.00,
            currency = "$",
            category = "Shopping",
            date = "Feb 22, 2025",
            remark = "New sneakers and jacket"
        ),
        Expense(
            id = "2",
            amount = 120.50,
            currency = "$",
            category = "Food & Dining",
            date = "Feb 21, 2025",
            remark = "Dinner with family at Italian Bistro"
        ),
        Expense(
            id = "3",
            amount = 85.00,
            currency = "$",
            category = "Utilities",
            date = "Feb 20, 2025",
            remark = "Monthly Electricity & Internet bill"
        ),
        Expense(
            id = "4",
            amount = 55.00,
            currency = "$",
            category = "Transportation",
            date = "Feb 19, 2025",
            remark = "Gas station refill"
        ),
        Expense(
            id = "5",
            amount = 50.00,
            currency = "$",
            category = "Health & Fitness",
            date = "Feb 18, 2025",
            remark = "Monthly Gym Membership"
        ),
        Expense(
            id = "6",
            amount = 45.20,
            currency = "$",
            category = "Food & Dining",
            date = "Feb 17, 2025",
            remark = "Weekly supermarket groceries"
        ),
        Expense(
            id = "7",
            amount = 40.00,
            currency = "$",
            category = "Entertainment",
            date = "Feb 16, 2025",
            remark = "Cinema movie tickets & popcorn"
        ),
        Expense(
            id = "8",
            amount = 35.00,
            currency = "$",
            category = "Transportation",
            date = "Feb 15, 2025",
            remark = "Taxi ride to airport"
        ),
        Expense(
            id = "9",
            amount = 15.00,
            currency = "$",
            category = "Food & Dining",
            date = "Feb 14, 2025",
            remark = "Morning coffee & pastry"
        )
    )
}
