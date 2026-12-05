package com.uilover.project290.data

import com.uilover.project290.data.model.AccountSummary
import com.uilover.project290.data.model.DailySpending
import com.uilover.project290.data.model.Transaction
import com.uilover.project290.data.model.TransactionIcon
import com.uilover.project290.data.model.TransactionType
import com.uilover.project290.ui.dashboard.DashboardUiState
import com.uilover.project290.ui.theme.IconBackgroundMint
import com.uilover.project290.ui.theme.IconBackgroundGrey
import com.uilover.project290.ui.theme.IconBackgroundTan

object MockData {
    val dashboardUiState : DashboardUiState = DashboardUiState(
        accountSummary = AccountSummary(
            currentBalance = 4250.00,
            monthlyChange = 320.50,
            totalIncome = 5400.00,
            totalExpenses = 11150.00
        ),

        dailySpending = listOf(
            DailySpending(dayLabel = "Mon", amount = 32.0, isHighlighted = false),
            DailySpending(dayLabel = "Tue", amount = 58.0, isHighlighted = true),
            DailySpending(dayLabel = "Wed", amount = 41.0, isHighlighted = false),
            DailySpending(dayLabel = "Thu", amount = 36.0, isHighlighted = false),
            DailySpending(dayLabel = "Fri", amount = 52.0, isHighlighted = false),
            DailySpending(dayLabel = "Sat", amount = 28.0, isHighlighted = false),
            DailySpending(dayLabel = "Sun", amount = 48.0, isHighlighted = false)
        ),
        averageDailySpend = 45.0,
        transactions = listOf(
            Transaction(
                id = "tx-1",
                title = "salary",
                subTitle = "Employer",
                amount = 3600.00,
                type = TransactionType.INCOME,
                icon = TransactionIcon.WALLET,
                iconBackgroundColor = IconBackgroundMint
            ),
            Transaction(
                id = "tx-2",
                title = "Artisan Roasters",
                subTitle = "Coffee Today, 8:42 AM",
                amount = 4.00,
                type = TransactionType.EXPENSE,
                icon = TransactionIcon.COFFEE,
                iconBackgroundColor = IconBackgroundMint
            ),
            Transaction(
                id = "tx-3",
                title = "Whole Foods Market",
                subTitle = "Grocery Yesterday",
                amount = 85.20,
                type = TransactionType.EXPENSE,
                icon = TransactionIcon.SHOPPING,
                iconBackgroundColor = IconBackgroundGrey
            ),
            Transaction(
                id = "tx-4",
                title = "MKetro Properties",
                subTitle = "Coffee Today, Oct 1",
                amount = 1200.00,
                type = TransactionType.EXPENSE,
                icon = TransactionIcon.HOME,
                iconBackgroundColor = IconBackgroundTan
            )
        ),
        isLoading = false
    )
}