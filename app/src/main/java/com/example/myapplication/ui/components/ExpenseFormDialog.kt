package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import com.example.myapplication.model.Expense
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.time.OffsetDateTime

/**
 * Composable Dialog for creating or editing an Expense item.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseFormDialog(
    expenseToEdit: Expense? = null,
    onDismiss: () -> Unit,
    onSave: (Expense) -> Unit
) {
    var amountText by remember { mutableStateOf(expenseToEdit?.amount?.toString() ?: "") }
    var currency by remember { mutableStateOf(expenseToEdit?.currency ?: "USD") }
    var category by remember { mutableStateOf(expenseToEdit?.category ?: "Food & Dining") }
    var remarkText by remember { mutableStateOf(expenseToEdit?.remark ?: "") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val categoryOptions = listOf(
        "Food & Dining",
        "Shopping",
        "Transportation",
        "Utilities",
        "Health & Fitness",
        "Entertainment"
    )

    var categoryExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(
                    id = if (expenseToEdit == null) R.string.new_expense else R.string.edit_expense
                ),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacer_medium))
            ) {
                // Amount Input Field
                OutlinedTextField(
                    value = amountText,
                    onValueChange = {
                        amountText = it
                        errorMessage = null
                    },
                    label = { Text(text = stringResource(id = R.string.amount)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    isError = errorMessage != null,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                // Currency Selection (USD vs KHR)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacer_small))
                ) {
                    Text(
                        text = stringResource(id = R.string.currency) + ":",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    FilterChip(
                        selected = currency == "USD",
                        onClick = { currency = "USD" },
                        label = { Text("USD ($)") }
                    )
                    FilterChip(
                        selected = currency == "KHR",
                        onClick = { currency = "KHR" },
                        label = { Text("KHR (៛)") }
                    )
                }

                // Category Selection Dropdown
                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = !categoryExpanded }
                ) {
                    OutlinedTextField(
                        value = getLocalizedCategoryName(category),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(text = stringResource(id = R.string.category)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = categoryExpanded,
                        onDismissRequest = { categoryExpanded = false }
                    ) {
                        categoryOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(text = getLocalizedCategoryName(option)) },
                                onClick = {
                                    category = option
                                    categoryExpanded = false
                                }
                            )
                        }
                    }
                }

                // Remark Field
                OutlinedTextField(
                    value = remarkText,
                    onValueChange = { remarkText = it },
                    label = { Text(text = stringResource(id = R.string.remark)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val parsedAmount = amountText.toDoubleOrNull()
                    if (parsedAmount == null || parsedAmount <= 0.0) {
                        errorMessage = "Please enter a valid positive amount"
                        return@TextButton
                    }

                    val expenseToSave = expenseToEdit?.copy(
                        amount = parsedAmount,
                        currency = currency,
                        category = category,
                        remark = remarkText.ifBlank { null }
                    ) ?: Expense(
                        amount = parsedAmount,
                        currency = currency,
                        category = category,
                        remark = remarkText.ifBlank { null },
                        createdDate = OffsetDateTime.now().toString()
                    )

                    onSave(expenseToSave)
                }
            ) {
                Text(
                    text = stringResource(id = R.string.save),
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(id = R.string.cancel))
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun ExpenseFormDialogPreview() {
    MyApplicationTheme {
        ExpenseFormDialog(
            onDismiss = {},
            onSave = {}
        )
    }
}
