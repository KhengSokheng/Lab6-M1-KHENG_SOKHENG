package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.components.CategorySpendingView
import com.example.myapplication.ui.components.ExpenseRow
import com.example.myapplication.ui.components.TotalExpenseCard
import com.example.myapplication.ui.theme.MyApplicationTheme

/**
 * Main Expense Dashboard Screen.
 * Assembles Scaffold, TopAppBar, Total Expense Card (D1),
 * Category Spending Breakdown (D2), and Recent Expenses LazyColumn (D3).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseDashboardScreen(
    expenses: List<Expense>,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.dashboard_title),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Section D1: This Month's Total Card
            item {
                TotalExpenseCard(expenses = expenses)
            }

            // Section D2: Spending by Category View
            item {
                CategorySpendingView(expenses = expenses)
            }

            // Section D3 Header: Recent Expenses
            item {
                Text(
                    text = stringResource(id = R.string.recent_expenses).uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 4.dp, top = 8.dp)
                )
            }

            // Section D3 Items: LazyColumn rows using ExpenseRow reusable composable
            items(
                items = expenses,
                key = { it.id }
            ) { expense ->
                ExpenseRow(expense = expense)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseDashboardScreenPreview() {
    MyApplicationTheme {
        ExpenseDashboardScreen(expenses = SampleData.sampleExpenses)
    }
}
