package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import com.example.myapplication.data.SampleData
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Composable D3 Row: Reusable ExpenseRow component taking an Expense parameter,
 * onDelete callback, and optional onEdit callback when tapped.
 */
@Composable
fun ExpenseRow(
    expense: Expense,
    onDeleteExpense: (Expense) -> Unit,
    onEditExpense: (Expense) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(id = R.dimen.padding_extra_small))
            .clickable { onEditExpense(expense) },
        shape = RoundedCornerShape(dimensionResource(id = R.dimen.row_corner_radius)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(id = R.dimen.row_elevation)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.padding_medium)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Category Icon Badge
            val categoryInitial = expense.category.firstOrNull()?.uppercaseChar() ?: 'E'
            val badgeContainerColor = MaterialTheme.colorScheme.primaryContainer
            val badgeContentColor = MaterialTheme.colorScheme.onPrimaryContainer

            Box(
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.category_badge_size))
                    .clip(CircleShape)
                    .background(badgeContainerColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = categoryInitial.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = badgeContentColor
                )
            }

            Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.spacer_medium)))

            // Details: Category, Remark, and Formatted Date
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = getLocalizedCategoryName(expense.category),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (!expense.remark.isNullOrBlank()) {
                    Text(
                        text = expense.remark,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                val formattedDate = expense.date.format(DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.US))
                Text(
                    text = formattedDate,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }

            Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.spacer_small)))

            // Amount
            Text(
                text = stringResource(id = R.string.amount_format, expense.amount),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.error
            )

            // Delete Action Button
            IconButton(
                onClick = { onDeleteExpense(expense) }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(id = R.string.delete_expense),
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun getLocalizedCategoryName(category: String): String {
    return when (category.lowercase()) {
        "shopping" -> stringResource(id = R.string.category_shopping)
        "food & dining", "food" -> stringResource(id = R.string.category_food)
        "utilities" -> stringResource(id = R.string.category_utilities)
        "transportation", "transport" -> stringResource(id = R.string.category_transportation)
        "health & fitness", "health" -> stringResource(id = R.string.category_health)
        "entertainment" -> stringResource(id = R.string.category_entertainment)
        else -> category
    }
}

@Preview(showBackground = true)
@Composable
fun ExpenseRowPreview() {
    MyApplicationTheme {
        ExpenseRow(
            expense = SampleData.sampleExpenses.first(),
            onDeleteExpense = {},
            onEditExpense = {}
        )
    }
}
