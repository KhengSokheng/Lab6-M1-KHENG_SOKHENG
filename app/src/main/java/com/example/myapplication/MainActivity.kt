package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.ExpenseDashboardScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "ExpenseTracker"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val expenses = remember {
                    mutableStateListOf<Expense>().apply {
                        addAll(SampleData.sampleExpenses)
                    }
                }
                val snackbarHostState = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                // Sample categories and remarks to rotate when adding new sample expenses
                val sampleCategories = remember {
                    listOf(
                        "Food & Dining" to "Dinner at local restaurant",
                        "Shopping" to "New clothing purchase",
                        "Transportation" to "Gas station refill",
                        "Utilities" to "Internet service payment",
                        "Entertainment" to "Movie tickets"
                    )
                }

                val onAddExpense: () -> Unit = {
                    val randomSample = sampleCategories.random()
                    val newExpense = Expense(
                        amount = (15..120).random().toDouble(),
                        currency = "USD",
                        category = randomSample.first,
                        date = LocalDate.now(),
                        remark = randomSample.second
                    )
                    expenses.add(0, newExpense)
                    Log.d(TAG, "Expense added: ${newExpense.category} - $${newExpense.amount}")

                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = getString(R.string.expense_added),
                            duration = SnackbarDuration.Short
                        )
                    }
                }

                val onDeleteExpense: (Expense) -> Unit = { expense ->
                    val index = expenses.indexOf(expense)
                    if (index != -1) {
                        expenses.removeAt(index)
                        Log.d(TAG, "Expense deleted: ${expense.category} - $${expense.amount}")

                        scope.launch {
                            val result = snackbarHostState.showSnackbar(
                                message = getString(R.string.expense_deleted),
                                actionLabel = getString(R.string.undo),
                                duration = SnackbarDuration.Short
                            )
                            if (result == SnackbarResult.ActionPerformed) {
                                val restoreIndex = index.coerceIn(0, expenses.size)
                                expenses.add(restoreIndex, expense)
                                Log.d(TAG, "Expense restored (Undo): ${expense.category} - $${expense.amount}")
                            }
                        }
                    }
                }

                ExpenseDashboardScreen(
                    expenses = expenses,
                    onAddExpense = onAddExpense,
                    onDeleteExpense = onDeleteExpense,
                    snackbarHostState = snackbarHostState
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")
    }
}
