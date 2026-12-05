package com.uilover.project290.ui.addexpense
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uilover.project290.data.AddExpenseMockData
import com.uilover.project290.data.FinanceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal
class AddExpenseViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AddExpenseMockData.addExpenseUiState.copy(amountText = "", recentToday = emptyList()))
    val uiState = _uiState.asStateFlow()
    fun onAmountChange(value: String) { _uiState.update { it.copy(amountText = value, error = null) } }
    fun onNoteChange(value: String) { _uiState.update { it.copy(note = value) } }
    fun onExpenseCategorySelected(id: String) { _uiState.update { it.copy(entryType = TransactionEntryType.EXPENSE, selectedExpenseCategoryId = id, selectedIncomeCategoryId = null) } }
    fun onIncomeCategorySelected(id: String) { _uiState.update { it.copy(entryType = TransactionEntryType.INCOME, selectedIncomeCategoryId = id) } }
    fun onRecentItemSelected(id: String) { }
    fun submit(onSuccess: () -> Unit) {
        val state = _uiState.value
        if (state.isSaving) return
        val cents = try { BigDecimal(state.amountText).movePointRight(2).longValueExact() } catch (_: Exception) { 0L }
        val category = if (state.entryType == TransactionEntryType.INCOME) state.incomeCategories.find { it.id == state.selectedIncomeCategoryId }?.name else state.expenseCategories.find { it.id == state.selectedExpenseCategoryId }?.name
        if (cents <= 0 || cents > 100000000000 || category == null) { _uiState.update { it.copy(error = "Enter a valid amount and select a category.") }; return }
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            try { FinanceRepository.add(state.entryType.name, category, state.note, cents); onSuccess() }
            catch (_: Exception) { _uiState.update { it.copy(error = "Could not save. Check your server connection.") } }
            finally { _uiState.update { it.copy(isSaving = false) } }
        }
    }
}
