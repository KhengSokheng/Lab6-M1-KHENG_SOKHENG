package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.ExpenseDashboardScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.viewmodel.ExpenseViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "ExpenseTracker"
    }

    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme(
                dynamicColor = false
            ) {
                val uiState by viewModel.uiState.collectAsState()
                val snackbarHostState = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                ExpenseDashboardScreen(
                    uiState = uiState,
                    onRetry = {
                        Log.d(TAG, "Retry triggered")
                        viewModel.loadExpenses()
                    },
                    onSaveExpense = { expenseToSave ->
                        val isExisting = (uiState as? com.example.myapplication.ui.viewmodel.ExpenseUiState.Success)
                            ?.expenses?.any { it.id == expenseToSave.id } == true

                        if (isExisting) {
                            Log.d(TAG, "Updating existing expense via API: ${expenseToSave.id}")
                            viewModel.updateExpense(
                                expense = expenseToSave,
                                onSuccess = {
                                    scope.launch {
                                        snackbarHostState.showSnackbar(getString(R.string.expense_updated))
                                    }
                                },
                                onError = { errorMsg ->
                                    scope.launch {
                                        snackbarHostState.showSnackbar(errorMsg)
                                    }
                                }
                            )
                        } else {
                            Log.d(TAG, "Adding new expense via API: ${expenseToSave.id}")
                            viewModel.addExpense(
                                expense = expenseToSave,
                                onSuccess = {
                                    scope.launch {
                                        snackbarHostState.showSnackbar(getString(R.string.expense_added))
                                    }
                                },
                                onError = { errorMsg ->
                                    scope.launch {
                                        snackbarHostState.showSnackbar(errorMsg)
                                    }
                                }
                            )
                        }
                    },
                    onDeleteExpense = { expenseToDelete ->
                        Log.d(TAG, "Deleting expense via API: ${expenseToDelete.id}")
                        viewModel.deleteExpense(
                            expense = expenseToDelete,
                            onSuccess = {
                                scope.launch {
                                    val result = snackbarHostState.showSnackbar(
                                        message = getString(R.string.expense_deleted),
                                        actionLabel = getString(R.string.undo),
                                        duration = SnackbarDuration.Short
                                    )
                                    if (result == SnackbarResult.ActionPerformed) {
                                        Log.d(TAG, "Restoring deleted expense (Undo) via API: ${expenseToDelete.id}")
                                        viewModel.addExpense(expenseToDelete)
                                    }
                                }
                            },
                            onError = { errorMsg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(errorMsg)
                                }
                            }
                        )
                    },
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
