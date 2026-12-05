package com.uilover.project290.data

import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.TrendingUp
import com.uilover.project290.ui.addexpense.AddExpenseUiState
import com.uilover.project290.ui.addexpense.model.ExpenseCategory
import com.uilover.project290.ui.addexpense.model.IncomeCategory
import com.uilover.project290.ui.addexpense.model.RecentTodayItem
import com.uilover.project290.ui.theme.CategoryBillsBg
import com.uilover.project290.ui.theme.CategoryBillsIcon
import com.uilover.project290.ui.theme.CategoryBusinessBg
import com.uilover.project290.ui.theme.CategoryBusinessIcon
import com.uilover.project290.ui.theme.CategoryFoodBg
import com.uilover.project290.ui.theme.CategoryFoodIcon
import com.uilover.project290.ui.theme.CategoryFunBg
import com.uilover.project290.ui.theme.CategoryFunIcon
import com.uilover.project290.ui.theme.CategoryHealthBg
import com.uilover.project290.ui.theme.CategoryHealthIcon
import com.uilover.project290.ui.theme.CategoryIncomeOtherBg
import com.uilover.project290.ui.theme.CategoryIncomeOtherIcon
import com.uilover.project290.ui.theme.CategoryInvestBg
import com.uilover.project290.ui.theme.CategoryInvestIcon
import com.uilover.project290.ui.theme.CategoryOtherBg
import com.uilover.project290.ui.theme.CategoryOtherIcon
import com.uilover.project290.ui.theme.CategorySalaryBg
import com.uilover.project290.ui.theme.CategorySalaryIcon
import com.uilover.project290.ui.theme.CategoryShopBg
import com.uilover.project290.ui.theme.CategoryShopIcon
import com.uilover.project290.ui.theme.CategoryTransitBg
import com.uilover.project290.ui.theme.CategoryTransitIcon
import com.uilover.project290.ui.theme.CategoryUtilityBg
import com.uilover.project290.ui.theme.CategoryUtilityIcon

object AddExpenseMockData {
    val addExpenseUiState: AddExpenseUiState= AddExpenseUiState (
        amountText = "0.00",
        note = "",
        selectedExpenseCategoryId = "food",
        selectedIncomeCategoryId = null,
        dateLabel = "Today, Oct 24",
        expenseCategories = listOf(
            ExpenseCategory( "food","Food", Icons.Default.Restaurant ,CategoryFoodBg, CategoryFoodIcon),
            ExpenseCategory(   "transit", "Transit", Icons.Default.DirectionsCar,CategoryTransitBg, CategoryTransitIcon),
            ExpenseCategory(   "fun", "Fun", Icons.Default.Movie, CategoryFunBg,CategoryFunIcon),
            ExpenseCategory(   "shop", "Shop", Icons.Default.ShoppingBag  , CategoryShopBg,  CategoryShopIcon),
            ExpenseCategory(   "bills", "Bills", Icons.Default.Receipt  , CategoryBillsBg,CategoryBillsIcon),
            ExpenseCategory(   "health", "Health", Icons.Default.HealthAndSafety  , CategoryHealthBg,CategoryHealthIcon),
            ExpenseCategory(   "utility", "Utility", Icons.Default.Bolt  , CategoryUtilityBg,CategoryUtilityIcon),
            ExpenseCategory(  "other", "Other", Icons.Default.MoreHoriz  , CategoryOtherBg,CategoryOtherIcon)
        ),

        incomeCategories = listOf(
            IncomeCategory("salary", "Salary", Icons.Default.AttachMoney,CategorySalaryBg, CategorySalaryIcon ),
            IncomeCategory("business", "Business", Icons.Default.Store, CategoryBusinessBg, CategoryBusinessIcon),
            IncomeCategory("invest", "Invent", Icons.Default.TrendingUp, CategoryInvestBg,CategoryInvestIcon),
            IncomeCategory("income_other", "Other", Icons.Default.CreditCard, CategoryIncomeOtherBg, CategoryIncomeOtherIcon),
        ),
    recentToday = listOf (
        RecentTodayItem(
            id = "recent-1",
            title = "Starbucks",
            category = "Food & Drink",
            amount = 4.50,
            icon = Icons.Default.Restaurant,
            iconBackgroundColor = CategoryFoodBg,
            iconColor = CategoryFoodIcon
        ),
        RecentTodayItem (
            id = "recent-2",
            title = "Uber Trip",
            category = "Transport",
            amount = 12.00,
            icon = Icons.Default.DirectionsCar,
            iconBackgroundColor = CategoryTransitBg,
            iconColor = CategoryTransitIcon
        )
    )

    )

}
