package com.bunseu.whoowesme.ui.adddebt

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.bunseu.whoowesme.R
import com.bunseu.whoowesme.WhoOwesMeApp
import com.bunseu.whoowesme.data.Debt
import com.bunseu.whoowesme.util.MoneyFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AddDebtUiState(
    val nameError: Int? = null,
    val amountError: Int? = null,
    val saved: Boolean = false
)

class AddDebtViewModel(private val app: WhoOwesMeApp) : ViewModel() {

    private val _uiState = MutableStateFlow(AddDebtUiState())
    val uiState: StateFlow<AddDebtUiState> = _uiState.asStateFlow()

    fun save(name: String, amountInput: String, currency: String) {
        val trimmedName = name.trim()
        val nameError = when {
            trimmedName.isEmpty() -> R.string.error_name_required
            trimmedName.length > 40 -> R.string.error_name_too_long
            else -> null
        }
        val amountCents = MoneyFormatter.parseToCents(amountInput)
        val amountError = when {
            amountInput.isBlank() -> R.string.error_amount_required
            amountCents == null -> R.string.error_amount_invalid
            else -> null
        }

        if (nameError != null || amountError != null || amountCents == null) {
            _uiState.update { it.copy(nameError = nameError, amountError = amountError) }
            return
        }

        viewModelScope.launch {
            app.repository.addDebt(
                Debt(personName = trimmedName, amountCents = amountCents, currency = currency)
            )
            _uiState.update { it.copy(saved = true) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                AddDebtViewModel(this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as WhoOwesMeApp)
            }
        }
    }
}
