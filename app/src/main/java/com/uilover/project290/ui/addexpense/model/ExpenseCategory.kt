package com.uilover.project290.ui.addexpense.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class ExpenseCategory (
    val id: String,
    val name: String,
    val icon: ImageVector,
    val backgroundColor: Color,
    val iconColor: Color
)