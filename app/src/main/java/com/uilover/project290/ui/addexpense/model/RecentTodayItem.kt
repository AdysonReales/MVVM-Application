package com.uilover.project290.ui.addexpense.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class RecentTodayItem (
    val id: String,
    val title: String,
    val category: String,
    val amount: Double,
    val icon: ImageVector,
    val iconBackgroundColor: Color,
    val iconColor: Color
)
