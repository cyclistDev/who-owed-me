package com.bunseu.whoowesme.data

data class DebtSummary(
    val totalUsdCents: Long = 0,
    val totalKhrCents: Long = 0,
    val unpaidCount: Int = 0
)
