package com.uilover.project290.ui.dashboard.components

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text


import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.uilover.project290.data.model.Transaction
import com.uilover.project290.data.model.TransactionIcon
import com.uilover.project290.data.model.TransactionType
import com.uilover.project290.ui.theme.Error
import com.uilover.project290.ui.theme.Primary
import com.uilover.project290.ui.theme.Success
import com.uilover.project290.util.formatSignedTransactionAmount

@Composable
fun TransactionListItem(
    transaction: Transaction,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(transaction.iconBackgroundColor),
                contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = transaction.icon.toImageVector(),
                contentDescription = transaction.title,
                tint = Primary,
                modifier = Modifier
                    .padding(14.dp)
            )

        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp)
        ) {
            Text(
                text = transaction.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = transaction.subTitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp)
            )

        }
        Text(
            text = formatSignedTransactionAmount(transaction.amount, transaction.type),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = when (transaction.type){
                TransactionType.INCOME -> Success
                TransactionType.EXPENSE -> Error
            },
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

    }
}

private fun TransactionIcon.toImageVector(): ImageVector = when (this) {
    TransactionIcon.WALLET -> Icons.Default.AccountBalanceWallet
    TransactionIcon.COFFEE -> Icons.Default.LocalCafe
    TransactionIcon.SHOPPING -> Icons.Default.ShoppingCart
    TransactionIcon.HOME -> Icons.Default.Home
}