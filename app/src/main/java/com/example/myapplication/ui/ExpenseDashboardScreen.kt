package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.components.CategorySpendingView
import com.example.myapplication.ui.components.ErrorView
import com.example.myapplication.ui.components.ExpenseFormDialog
import com.example.myapplication.ui.components.ExpenseRow
import com.example.myapplication.ui.components.LoadingView
import com.example.myapplication.ui.components.TotalExpenseCard
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.viewmodel.ExpenseUiState

/**
 * Main Expense Dashboard Screen.
 * STATELESS COMPOSABLE: Responds to ExpenseUiState (Loading D10, Error D11, Success).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseDashboardScreen(
    uiState: ExpenseUiState,
    onRetry: () -> Unit,
    onSaveExpense: (Expense) -> Unit,
    onDeleteExpense: (Expense) -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
) {
    var showFormDialog by remember { mutableStateOf(false) }
    var selectedExpenseForEdit by remember { mutableStateOf<Expense?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.dashboard_title),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
        floatingActionButton = {
            if (uiState is ExpenseUiState.Success) {
                FloatingActionButton(
                    onClick = {
                        selectedExpenseForEdit = null
                        showFormDialog = true
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(id = R.string.add_expense),
                    )
                }
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState) {
                is ExpenseUiState.Loading -> {
                    // D10 Loading View
                    LoadingView()
                }

                is ExpenseUiState.Error -> {
                    // D11 Error View with Retry Button
                    ErrorView(
                        message = uiState.message,
                        onRetry = onRetry
                    )
                }

                is ExpenseUiState.Success -> {
                    val expenses = uiState.expenses
                    val isEmpty by remember(expenses) {
                        derivedStateOf { expenses.isEmpty() }
                    }

                    if (isEmpty) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(dimensionResource(id = R.dimen.padding_large)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = stringResource(id = R.string.no_expenses_yet),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                                textAlign = TextAlign.Center,
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(dimensionResource(id = R.dimen.padding_large)),
                            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacer_large)),
                        ) {
                            item {
                                TotalExpenseCard(expenses = expenses)
                            }

                            item {
                                CategorySpendingView(expenses = expenses)
                            }

                            item {
                                Text(
                                    text = stringResource(id = R.string.recent_expenses),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(
                                        start = dimensionResource(id = R.dimen.padding_extra_small),
                                        top = dimensionResource(id = R.dimen.padding_small)
                                    ),
                                )
                            }

                            items(
                                items = expenses,
                                key = { it.id }
                            ) { expense ->
                                ExpenseRow(
                                    expense = expense,
                                    onDeleteExpense = onDeleteExpense,
                                    onEditExpense = {
                                        selectedExpenseForEdit = expense
                                        showFormDialog = true
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showFormDialog) {
        ExpenseFormDialog(
            expenseToEdit = selectedExpenseForEdit,
            onDismiss = {
                showFormDialog = false
                selectedExpenseForEdit = null
            },
            onSave = { expenseToSave ->
                showFormDialog = false
                selectedExpenseForEdit = null
                onSaveExpense(expenseToSave)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseDashboardScreenPreview() {
    MyApplicationTheme {
        ExpenseDashboardScreen(
            uiState = ExpenseUiState.Success(SampleData.sampleExpenses),
            onRetry = {},
            onSaveExpense = {},
            onDeleteExpense = {},
            snackbarHostState = remember { SnackbarHostState() },
        )
    }
}
