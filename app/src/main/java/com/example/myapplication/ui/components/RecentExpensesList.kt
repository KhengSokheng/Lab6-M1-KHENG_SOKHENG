package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense

/**
 * Composable D3 List View: Displays the header and list of recent expenses.
 * Uses the reusable ExpenseRow for each expense item.
 */
@Composable
fun RecentExpensesList(
    expenses: List<Expense>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = "RECENT EXPENSES",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.2.sp,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        expenses.forEach { expense ->
            ExpenseRow(expense = expense)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecentExpensesListPreview() {
    RecentExpensesList(expenses = SampleData.sampleExpenses)
}
