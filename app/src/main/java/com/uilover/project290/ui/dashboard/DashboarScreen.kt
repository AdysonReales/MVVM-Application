package com.uilover.project290.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontVariation.weight
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uilover.project290.data.MockData
import com.uilover.project290.data.model.Transaction
import com.uilover.project290.ui.dashboard.components.BalanceCard
import com.uilover.project290.ui.dashboard.components.DashboardTopBar
import com.uilover.project290.ui.dashboard.components.SpendingChartCard
import com.uilover.project290.ui.dashboard.components.TransactionListItem
import com.uilover.project290.ui.theme.FinancialClarityTheme
import com.uilover.project290.ui.theme.Outline
import com.uilover.project290.ui.theme.Primary

@Composable
fun DashboardScreen(
    onMenuClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    modifier : Modifier = Modifier,
    viewModel: DashboardViewModel = viewModel()
){
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) { viewModel.refresh() }
    if (uiState.isLoading) Text("Loading transactions...", modifier = Modifier.padding(24.dp))
    else if (uiState.error != null) Column(modifier = Modifier.padding(24.dp)) {
        Text(uiState.error ?: "")
        Button(onClick = viewModel::refresh) { Text("Retry") }
    } else DashboardContent(
        uiState = uiState,
        onMenuClick = onMenuClick,
        onSeeAllClick = onSeeAllClick,
        modifier = modifier
    )
}

@Composable
fun DashboardContent(
    uiState: DashboardUiState,
    onMenuClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
//            .weight(1f)
            .padding(horizontal = 16.dp)
    ) {
        DashboardTopBar(onMenuClick = onMenuClick)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            BalanceCard(accountSummary = uiState.accountSummary)

            Spacer(modifier = Modifier.height(24.dp))

            SpendingChartCard(
                dailySpending = uiState.dailySpending,
                averageDailySpend = uiState.averageDailySpend,
            )

            Spacer(modifier = Modifier.height(24.dp))

            RecentTransactionsSection(
                transactions = uiState.transactions,
                onSeeAllClick = onSeeAllClick
            )

            Spacer(modifier = Modifier.height(88.dp))
        }
    }
}


@Composable
private fun RecentTransactionsSection(
    transactions: List<Transaction>,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Text(
                text = "Recent Transactions",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = onSeeAllClick) {
                Text(
                    text = "See All",
                    style = MaterialTheme.typography.labelSmall,
                    color = Primary
                )
            }
        }

        if (transactions.isEmpty()) Text("No transactions yet. Tap + to add one.", modifier = Modifier.padding(vertical = 16.dp))
        transactions.forEachIndexed { index, transaction ->
            TransactionListItem(transaction)
            if (index < transactions.lastIndex) {
                HorizontalDivider(color  = Outline, thickness = 1.dp)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DashboardScreenPreview() {
    FinancialClarityTheme {
        DashboardContent(
                uiState = MockData.dashboardUiState,
            onMenuClick = {},
            onSeeAllClick = {}
        )
    }
}