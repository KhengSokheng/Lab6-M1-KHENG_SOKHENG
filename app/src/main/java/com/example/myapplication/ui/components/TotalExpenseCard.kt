package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
 * Composable D1: Displays This Month's Total Expenses calculated dynamically.
 */
@Composable
fun TotalExpenseCard(
    expenses: List<Expense>,
    modifier: Modifier = Modifier,
) {
    // Dynamically calculate total expense amount
    val totalAmount = expenses.sumOf { it.amount }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(dimensionResource(id = R.dimen.card_corner_radius)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(id = R.dimen.card_elevation),
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_extra_large)),
        ) {
            Text(
                text = stringResource(id = R.string.this_month_total),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_small)))

            Row(
                verticalAlignment = Alignment.Bottom,
            ) {
                Text(
                    text = stringResource(id = R.string.currency_amount_format, totalAmount),
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.ExtraBold,
                )

                Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.spacer_small)))

                Text(
                    text = stringResource(id = R.string.expenses_count, expenses.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                    modifier = Modifier.padding(bottom = dimensionResource(id = R.dimen.padding_extra_small)),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TotalExpenseCardPreview() {
    MyApplicationTheme {
        TotalExpenseCard(expenses = SampleData.sampleExpenses)
    }
}
