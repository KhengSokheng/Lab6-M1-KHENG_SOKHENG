package com.example.myapplication.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Expense
import com.example.myapplication.repository.ExpenseRepository
import com.example.myapplication.repository.ExpenseRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExpenseViewModel(
    private val repository: ExpenseRepository = ExpenseRepositoryImpl(),
) : ViewModel() {

    companion object {
        private const val TAG = "ExpenseTracker"
    }

    private val _uiState = MutableStateFlow<ExpenseUiState>(ExpenseUiState.Loading)
    val uiState: StateFlow<ExpenseUiState> = _uiState.asStateFlow()

    init {
        loadExpenses()
    }

    fun loadExpenses() {
        viewModelScope.launch {
            _uiState.value = ExpenseUiState.Loading
            try {
                val list = repository.getExpenses()
                _uiState.value = ExpenseUiState.Success(list)
                Log.d(TAG, "Loaded ${list.size} expenses from API")
            } catch (e: Exception) {
                Log.e(TAG, "Error loading expenses", e)
                _uiState.value = ExpenseUiState.Error(
                    e.localizedMessage ?: "Failed to connect to Expense API"
                )
            }
        }
    }

    fun addExpense(expense: Expense, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.addExpense(expense)
                Log.d(TAG, "Added expense via API: ${expense.category} - $${expense.amount}")
                loadExpenses()
                onSuccess()
            } catch (e: Exception) {
                Log.e(TAG, "Error adding expense", e)
                onError(e.localizedMessage ?: "Failed to add expense")
            }
        }
    }

    fun updateExpense(expense: Expense, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.updateExpense(expense.id, expense)
                Log.d(TAG, "Updated expense via API: ${expense.id}")
                loadExpenses()
                onSuccess()
            } catch (e: Exception) {
                Log.e(TAG, "Error updating expense", e)
                onError(e.localizedMessage ?: "Failed to update expense")
            }
        }
    }

    fun deleteExpense(expense: Expense, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.deleteExpense(expense.id)
                Log.d(TAG, "Deleted expense via API: ${expense.id}")
                loadExpenses()
                onSuccess()
            } catch (e: Exception) {
                Log.e(TAG, "Error deleting expense", e)
                onError(e.localizedMessage ?: "Failed to delete expense")
            }
        }
    }
}
