package com.bunseu.whoowesme.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bunseu.whoowesme.WhoOwesMeApp
import com.bunseu.whoowesme.data.Debt
import com.bunseu.whoowesme.data.DebtSummary
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val debts: List<Debt> = emptyList(),
    val summary: DebtSummary = DebtSummary(),
    val isEmpty: Boolean = true
)

class HomeViewModel(private val app: WhoOwesMeApp) : ViewModel() {

    private val repo = app.repository

    val uiState: StateFlow<HomeUiState> =
        combine(repo.unpaidDebts, repo.summary) { debts, summary ->
            HomeUiState(debts = debts, summary = summary, isEmpty = debts.isEmpty())
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = HomeUiState()
        )

    fun markPaid(debtId: Long) {
        viewModelScope.launch { repo.markPaid(debtId) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                HomeViewModel(this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as WhoOwesMeApp)
            }
        }
    }
}
