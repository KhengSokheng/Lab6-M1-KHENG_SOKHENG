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
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.theme.MyApplicationTheme

/**
 * Composable D3 List View: Displays the header and list of recent expenses.
 * Uses the reusable ExpenseRow for each expense item.
 */
@Composable
fun RecentExpensesList(
    expenses: List<Expense>,
    onDeleteExpense: (Expense) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = stringResource(id = R.string.recent_expenses),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                horizontal = dimensionResource(id = R.dimen.padding_extra_small),
                vertical = dimensionResource(id = R.dimen.padding_extra_small)
            ),
        )

        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_small)))

        expenses.forEach { expense ->
            ExpenseRow(
                expense = expense,
                onDeleteExpense = onDeleteExpense,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecentExpensesListPreview() {
    MyApplicationTheme {
        RecentExpensesList(expenses = SampleData.sampleExpenses)
    }
}
