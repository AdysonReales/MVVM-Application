package com.uilover.project290.ui.dashboard

import com.uilover.project290.data.model.AccountSummary
import com.uilover.project290.data.model.DailySpending
import com.uilover.project290.data.model.Transaction

data class DashboardUiState (
    val accountSummary: AccountSummary = AccountSummary(0.0, 0.0, 0.0, 0.0    ),
    val dailySpending: List<DailySpending> = emptyList(),
    val averageDailySpend: Double = 0.0,
    val transactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)