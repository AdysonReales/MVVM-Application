package com.uilover.project290.data.model

import androidx.compose.ui.graphics.Color

data class Transaction (
    val id: String,
    val title: String,
    val subTitle: String,
    val amount: Double,
    val type: TransactionType,
    val icon: TransactionIcon,
    val iconBackgroundColor: Color
)