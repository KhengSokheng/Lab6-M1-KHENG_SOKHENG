package com.example.myapplication.repository

import com.example.myapplication.model.Expense
import com.example.myapplication.network.ExpenseApiService
import com.example.myapplication.network.RetrofitClient

interface ExpenseRepository {
    suspend fun getExpenses(): List<Expense>
    suspend fun getExpenseById(id: String): Expense
    suspend fun addExpense(expense: Expense): Expense
    suspend fun updateExpense(id: String, expense: Expense): Expense
    suspend fun deleteExpense(id: String)
}

class ExpenseRepositoryImpl(
    private val apiService: ExpenseApiService = RetrofitClient.apiService
) : ExpenseRepository {

    override suspend fun getExpenses(): List<Expense> {
        return apiService.getExpenses()
    }

    override suspend fun getExpenseById(id: String): Expense {
        return apiService.getExpenseById(id)
    }

    override suspend fun addExpense(expense: Expense): Expense {
        return apiService.addExpense(expense)
    }

    override suspend fun updateExpense(id: String, expense: Expense): Expense {
        return apiService.updateExpense(id, expense)
    }

    override suspend fun deleteExpense(id: String) {
        apiService.deleteExpense(id)
    }
}
