package com.uilover.project290.ui.addexpense.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.uilover.project290.ui.addexpense.TransactionEntryType
import com.uilover.project290.ui.addexpense.model.IncomeCategory
import com.uilover.project290.ui.theme.OnSurface

@Composable
fun IncomeCategoryRow(
    categories: List<IncomeCategory>,
    selectedCategoryId: String?,
    entryType: TransactionEntryType,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
){
    Column(modifier = modifier.fillMaxWidth()) {
     Text(
         text = "Income Categories",
         style = MaterialTheme.typography.titleMedium,
         fontWeight = FontWeight.Bold,
         color = OnSurface
     )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
             categories.forEach { category ->
                 CategoryGridItem(
                     label = category.name,
                     icon = category.icon,
                     backgroundColor = category.backgroundColor,
                     iconColor = category.iconColor,
                     isSelected = entryType == TransactionEntryType.INCOME &&
                        category.id == selectedCategoryId,
                     onClick = { onCategorySelected(category.id)},
                     modifier = Modifier.weight(1f)
                 )
             }
        }
    }
}