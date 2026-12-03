package com.bunseu.whoowesme.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Single source of truth for debts. ViewModels talk to this,
 * never to the DAO or database directly.
 */
class DebtRepository(private val debtDao: DebtDao) {

    val unpaidDebts: Flow<List<Debt>> = debtDao.getUnpaidDebts()

    /** Totals grouped by currency — USD and KHR are never summed together. */
    val summary: Flow<DebtSummary> = unpaidDebts.map { debts ->
        DebtSummary(
            totalUsdCents = debts.filter { it.currency == "USD" }.sumOf { it.amountCents },
            totalKhrCents = debts.filter { it.currency == "KHR" }.sumOf { it.amountCents },
            unpaidCount = debts.size
        )
    }

    suspend fun addDebt(debt: Debt): Long = debtDao.insert(debt)

    suspend fun markPaid(id: Long) = debtDao.markPaid(id)
}
