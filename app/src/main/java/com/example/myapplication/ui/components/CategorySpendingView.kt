package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.theme.MyApplicationTheme

/**
 * Composable D2: Spending by Category.
 * Displays each category with its total amount using theme color roles.
 * Bigger spending visually looks bigger using proportional Box indicators.
 */
@Composable
fun CategorySpendingView(
    expenses: List<Expense>,
    modifier: Modifier = Modifier,
) {
    // Group expenses by category and calculate total per category
    val categoryTotals = expenses
        .groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { it.amount } }
        .toList()
        .sortedByDescending { it.second } // Sort descending so biggest spending comes first

    val maxSpending = categoryTotals.maxOfOrNull { it.second } ?: 1.0
    val grandTotal = expenses.sumOf { it.amount }.coerceAtLeast(1.0)

    // Palette derived exclusively from MaterialTheme colorScheme roles (No hardcoded Color literals!)
    val categoryColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.error,
        MaterialTheme.colorScheme.surfaceTint,
        MaterialTheme.colorScheme.outline
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(dimensionResource(id = R.dimen.card_corner_radius)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(id = R.dimen.card_elevation_small),
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_large)),
        ) {
            Text(
                text = stringResource(id = R.string.spending_by_category),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                fontWeight = FontWeight.Bold,
            )

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_medium)))

            categoryTotals.forEachIndexed { index, (category, amount) ->
                val fractionOfMax = (amount / maxSpending).toFloat().coerceIn(0.05f, 1.0f)
                val percentage = (amount / grandTotal) * 100
                val color = categoryColors[index % categoryColors.size]

                CategoryItemRow(
                    category = category,
                    amount = amount,
                    percentage = percentage,
                    fractionOfMax = fractionOfMax,
                    barColor = color,
                )

                if (index < categoryTotals.size - 1) {
                    Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_medium)))
                }
            }
        }
    }
}

@Composable
private fun CategoryItemRow(
    category: String,
    amount: Double,
    percentage: Double,
    fractionOfMax: Float,
    barColor: Color,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        // Label Row: Category Name, Percentage, and Amount
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Category color badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(dimensionResource(id = R.dimen.badge_corner_radius)))
                        .background(barColor)
                        .padding(
                            horizontal = dimensionResource(id = R.dimen.spacer_small),
                            vertical = dimensionResource(id = R.dimen.padding_extra_small)
                        ),
                )

                Spacer(modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_extra_small)))

                Text(
                    text = getLocalizedCategoryName(category),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Text(
                text = stringResource(id = R.string.category_amount_format, amount, percentage),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_small)))

        // Visual Bar Container: Bigger spending gets a visually wider filled box!
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(id = R.dimen.category_bar_height))
                .clip(RoundedCornerShape(dimensionResource(id = R.dimen.bar_corner_radius)))
                .background(barColor.copy(alpha = 0.2f)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fractionOfMax)
                    .height(dimensionResource(id = R.dimen.category_bar_height))
                    .clip(RoundedCornerShape(dimensionResource(id = R.dimen.bar_corner_radius)))
                    .background(barColor),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategorySpendingViewPreview() {
    MyApplicationTheme {
        CategorySpendingView(expenses = SampleData.sampleExpenses)
    }
}
