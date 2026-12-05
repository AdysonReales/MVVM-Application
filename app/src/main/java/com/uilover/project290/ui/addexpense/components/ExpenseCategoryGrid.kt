package com.uilover.project290.ui.addexpense.components

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.uilover.project290.ui.addexpense.TransactionEntryType
import com.uilover.project290.ui.addexpense.model.ExpenseCategory
import com.uilover.project290.ui.theme.OnSurface

@Composable
fun ExpenseCategoryGrid(
    categories: List<ExpenseCategory>,
    selectedCategoryId: String,
    entryType: TransactionEntryType,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
){
    var rowCount = (categories.size + 3) / 4
    val itemCount: Int = 0;
    Column( modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Expense Categories",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = OnSurface
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(count = 4),
            modifier = Modifier
                .fillMaxWidth()
                .height((rowCount * 104).dp)
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            userScrollEnabled = false
        ) {
            var itemCount = 0
            items(categories, key = { it.id }) { category ->
                Log.i("ExpenseCategoryGrid", itemCount.toString())
                itemCount = itemCount + 1
                CategoryGridItem(
                    label = category.name,
                    icon = category.icon,
                    backgroundColor = category.backgroundColor,
                    iconColor = category.iconColor,
                    isSelected = entryType == TransactionEntryType.EXPENSE &&
                       category.id == selectedCategoryId,
                    onClick = { onCategorySelected(category.id) }
                )
            }
        }
    }
}