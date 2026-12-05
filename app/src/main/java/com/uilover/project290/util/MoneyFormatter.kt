package com.uilover.project290.util

import com.uilover.project290.data.model.TransactionType
import com.uilover.project290.util.currencyFormat
import java.text.NumberFormat
import java.util.Locale

private val currencyFormat: NumberFormat = NumberFormat.getCurrencyInstance(Locale.US)

fun formatCurrency(amount: Double): String = currencyFormat.format(amount)

fun formatSignedTransactionAmount(amount: Double, type: TransactionType): String {
    val formatted = currencyFormat.format(kotlin.math.abs (amount))
    return when (type) {
        TransactionType.INCOME -> formatted.replaceFirst("$", "+$")
        TransactionType.EXPENSE -> formatted.replaceFirst("$", "-$")
    }
}
fun formatChangeAmount(amount: Double): String {
    val formatted = currencyFormat.format(kotlin.math.abs(amount))
    val sign = if (amount < 0) "-" else "+"
    return "$sign$formatted this month"
}