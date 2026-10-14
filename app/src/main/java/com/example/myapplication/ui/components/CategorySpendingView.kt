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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import java.util.Locale

/**
 * Composable D2: Spending by Category.
 * Displays each category with its total amount.
 * Bigger spending visually looks bigger using proportional Box indicators.
 */
@Composable
fun CategorySpendingView(
    expenses: List<Expense>,
    modifier: Modifier = Modifier
) {
    // Group expenses by category and calculate total per category
    val categoryTotals = expenses
        .groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { it.amount } }
        .toList()
        .sortedByDescending { it.second } // Sort descending so biggest spending comes first

    val maxSpending = categoryTotals.maxOfOrNull { it.second } ?: 1.0
    val grandTotal = expenses.sumOf { it.amount }.coerceAtLeast(1.0)
    val currencySymbol = expenses.firstOrNull()?.currency ?: "$"

    // Category colors palette
    val categoryColors = listOf(
        Color(0xFF6750A4), // Purple
        Color(0xFF006874), // Teal
        Color(0xFF984061), // Rose
        Color(0xFF705D00), // Gold
        Color(0xFF2E6A4F), // Green
        Color(0xFF8C4A00)  // Orange
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "SPENDING BY CATEGORY",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            categoryTotals.forEachIndexed { index, (category, amount) ->
                val fractionOfMax = (amount / maxSpending).toFloat().coerceIn(0.05f, 1.0f)
                val percentage = (amount / grandTotal) * 100
                val color = categoryColors[index % categoryColors.size]

                CategoryItemRow(
                    category = category,
                    amount = amount,
                    currencySymbol = currencySymbol,
                    percentage = percentage,
                    fractionOfMax = fractionOfMax,
                    barColor = color
                )

                if (index < categoryTotals.size - 1) {
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun CategoryItemRow(
    category: String,
    amount: Double,
    currencySymbol: String,
    percentage: Double,
    fractionOfMax: Float,
    barColor: Color
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Label Row: Category Name, Percentage, and Amount
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Category color badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(barColor)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )

                Spacer(modifier = Modifier.padding(4.dp))

                Text(
                    text = category,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = String.format(
                    Locale.US,
                    "%s%.2f (%.1f%%)",
                    currencySymbol,
                    amount,
                    percentage
                ),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Visual Bar Container: Bigger spending gets a visually wider/larger filled box!
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(RoundedCornerShape(7.dp))
                .background(barColor.copy(alpha = 0.2f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fractionOfMax)
                    .height(14.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(barColor)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategorySpendingViewPreview() {
    CategorySpendingView(expenses = SampleData.sampleExpenses)
}
