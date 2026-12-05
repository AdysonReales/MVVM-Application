package com.uilover.project290.ui.addexpense

import com.uilover.project290.ui.addexpense.model.ExpenseCategory
import com.uilover.project290.ui.addexpense.model.IncomeCategory
import com.uilover.project290.ui.addexpense.model.RecentTodayItem

enum class TransactionEntryType{
    EXPENSE,
    INCOME
}
data class AddExpenseUiState(
    val amountText: String = "0.00",
    val note: String = "",
    val entryType: TransactionEntryType = TransactionEntryType.EXPENSE,
    val selectedExpenseCategoryId: String = "food",
    val selectedIncomeCategoryId: String? = null,
    val dateLabel: String = "Today, Oct 24",
    val expenseCategories: List<ExpenseCategory> = emptyList(),
    val incomeCategories: List<IncomeCategory> = emptyList(),
    val error: String? = null,
    val isSaving: Boolean = false,
    val recentToday: List<RecentTodayItem> = emptyList(),
) {
    val primaryActionLabel: String
        get() = when (entryType) {
            TransactionEntryType.EXPENSE -> "Add Expense"
            TransactionEntryType.INCOME -> "Add Income"
        }
}