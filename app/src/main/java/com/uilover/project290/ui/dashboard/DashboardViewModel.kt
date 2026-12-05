package com.uilover.project290.ui.dashboard
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uilover.project290.data.FinanceRepository
import com.uilover.project290.data.model.*
import com.uilover.project290.ui.theme.IconBackgroundMint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class DashboardViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState(isLoading = true))
    val uiState = _uiState.asStateFlow()
    fun refresh() { viewModelScope.launch {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        try {
            val rows = FinanceRepository.load()
            var income = 0.0; var expenses = 0.0; var monthChange = 0.0
            val days = (6 downTo 0).map { offset -> Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -offset) } }
            val sums = DoubleArray(7)
            val dateKey = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }
            val transactions = (0 until rows.length()).map { i ->
                val row = rows.getJSONObject(i); val amount = row.getLong("cents") / 100.0
                val type = TransactionType.valueOf(row.getString("type")); val date = parser.parse(row.getString("created_at"))!!
                if (type == TransactionType.INCOME) income += amount else expenses += amount
                val now = Calendar.getInstance(); val current = Calendar.getInstance().apply { time = date }
                if (now.get(Calendar.YEAR) == current.get(Calendar.YEAR) && now.get(Calendar.MONTH) == current.get(Calendar.MONTH)) monthChange += if (type == TransactionType.INCOME) amount else -amount
                if (type == TransactionType.EXPENSE) days.indexOfFirst { dateKey.format(it.time) == dateKey.format(date) }.let { if (it >= 0) sums[it] += amount }
                val category = row.getString("category"); val note = row.getString("note")
                Transaction(row.getLong("id").toString(), note.ifBlank { category }, category + " - " + dateKey.format(date), amount, type, TransactionIcon.WALLET, IconBackgroundMint)
            }
            val labels = SimpleDateFormat("EEE", Locale.US)
            _uiState.value = DashboardUiState(AccountSummary(income - expenses, monthChange, income, expenses), days.mapIndexed { i, d -> DailySpending(labels.format(d.time), sums[i], i == 6) }, sums.sum()/7, transactions)
        } catch (e: Exception) { _uiState.value = _uiState.value.copy(isLoading = false, error = "Unable to reach the server. Check that it is running, then retry.") }
    } }
}
