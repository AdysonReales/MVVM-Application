package com.uilover.project290.ui.addexpense.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.uilover.project290.data.model.TransactionType
import com.uilover.project290.ui.addexpense.model.RecentTodayItem
import com.uilover.project290.ui.common.SectionLabel
import com.uilover.project290.ui.theme.FinancialClarityThemeDefaults
import com.uilover.project290.ui.theme.InputSurface
import com.uilover.project290.ui.theme.OnSurface
import com.uilover.project290.ui.theme.OnSurfaceVariant
import com.uilover.project290.ui.theme.Outline
import com.uilover.project290.util.formatSignedTransactionAmount

@Composable
fun RecentTodaySection(
    items: List<RecentTodayItem>,
    onItemClick: (String)-> Unit,
    modifier: Modifier = Modifier
){
    Column(modifier = modifier.fillMaxWidth()){
        SectionLabel(text = "RECENT TODAY")

        Column(
            modifier  = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .clip(RoundedCornerShape(size = 12.dp))
                .background(color = InputSurface)
        ){
            items.forEachIndexed { index, item ->
                RecentTodayListItem(
                    item = item,
                    onClick = {onItemClick( item.id) }
                )
                if(index < items.lastIndex){
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = Outline,
                        thickness = 1.dp
                    )
                }
            }
        }

    }
}

@Composable
fun RecentTodayListItem(
    item: RecentTodayItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(modifier = modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(item.iconBackgroundColor),
            contentAlignment = Alignment.Center
        ){
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = item.iconColor,
                modifier = Modifier.size(22.dp)
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = OnSurface
            )
            Text(
                text = item.category,
                style = MaterialTheme.typography.labelSmall,
                color = OnSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
        Text(
            text = formatSignedTransactionAmount(item.amount, type = TransactionType.EXPENSE),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = FinancialClarityThemeDefaults.error
        )
    }
}
