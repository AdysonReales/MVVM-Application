package com.uilover.project290.ui.addexpense
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uilover.project290.data.AddExpenseMockData
import com.uilover.project290.ui.addexpense.components.AddExpenseTopBar
import com.uilover.project290.ui.addexpense.components.AmountInputSection
import com.uilover.project290.ui.addexpense.components.DateSelectionCard
import com.uilover.project290.ui.addexpense.components.ExpenseCategoryGrid
import com.uilover.project290.ui.addexpense.components.IncomeCategoryRow
import com.uilover.project290.ui.addexpense.components.NoteInputSection
import com.uilover.project290.ui.addexpense.components.RecentTodaySection
import com.uilover.project290.ui.common.FinancialClarityPrimaryButton
import com.uilover.project290.ui.theme.FinancialClarityTheme
import com.uilover.project290.ui.theme.Surface

@Composable
fun AddExpenseScreen(
    onBackClick: () -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddExpenseViewModel = viewModel()
){
    val uiState by viewModel.uiState.collectAsState()

    AddExpenseContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onSubmitClick = { viewModel.submit(onSubmitClick) },
        onAmountChange = viewModel::onAmountChange,
        onNoteChange = viewModel::onNoteChange,
        onExpenseCategorySelected = viewModel::onExpenseCategorySelected,
        onIncomeCategorySelected = viewModel::onIncomeCategorySelected,
        onRecentItemSelected = viewModel::onRecentItemSelected,
        modifier = modifier
    )
}
@Composable
fun AddExpenseContent(
    uiState: AddExpenseUiState,
    onBackClick: () -> Unit,
    onSubmitClick: () ->Unit,
    onAmountChange: (String) ->Unit,
    onNoteChange: (String) ->Unit,
    onExpenseCategorySelected: (String) ->Unit,
    onIncomeCategorySelected: (String) ->Unit,
    onRecentItemSelected: (String) ->Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Surface,
        topBar = {AddExpenseTopBar(onBackClick = onBackClick)},
        bottomBar = {
            FinancialClarityPrimaryButton(
                text = uiState.primaryActionLabel,
                onClick = onSubmitClick,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .navigationBarsPadding()
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
                if (uiState.error != null) Text(uiState.error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(vertical = 12.dp))
                if (uiState.isSaving) Text("Saving...")
                AmountInputSection(
                    amount = uiState.amountText,
                    onAmountChange = onAmountChange
                )

                Spacer(modifier = Modifier.height(24.dp))


                NoteInputSection(
                    note = uiState.note,
                    onNoteChange = onNoteChange
                )

                Spacer(modifier = Modifier.height(24.dp))

                ExpenseCategoryGrid(
                    categories = uiState.expenseCategories,
                    selectedCategoryId  = uiState.selectedExpenseCategoryId,
                    entryType = uiState.entryType,
                    onCategorySelected = onExpenseCategorySelected
                )

                Spacer(modifier = Modifier.height(24.dp))

                IncomeCategoryRow(
                    categories = uiState.incomeCategories,
                    selectedCategoryId = uiState.selectedIncomeCategoryId,
                    entryType = uiState.entryType,
                    onCategorySelected = onIncomeCategorySelected
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text("Date: Today", style = MaterialTheme.typography.bodyMedium)

                Spacer(modifier = Modifier.height(24.dp))

                RecentTodaySection (
                    items = uiState.recentToday,
                    onItemClick = onRecentItemSelected
                )

                Spacer(modifier = Modifier.height(16.dp))

            }
        }
 }

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AddExpenseScreenPreview() {
    FinancialClarityTheme {
        AddExpenseContent(
            uiState = AddExpenseMockData.addExpenseUiState,
            onBackClick = {},
            onSubmitClick = {},
            onAmountChange = {},
            onNoteChange = {},
            onExpenseCategorySelected = {},
            onRecentItemSelected = {},
            onIncomeCategorySelected = {}
        )
    }

}