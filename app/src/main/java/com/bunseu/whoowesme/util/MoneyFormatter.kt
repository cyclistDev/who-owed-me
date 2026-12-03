package com.bunseu.whoowesme.util

import java.util.Locale

/**
 * Formats amounts stored as cents.
 * USD shows 2 decimals; KHR shows whole riels (KHR has no minor unit in practice).
 */
object MoneyFormatter {

    fun format(amountCents: Long, currency: String): String = when (currency) {
        "KHR" -> "៛" + String.format(Locale.US, "%,.0f", amountCents / 100.0)
        else -> "$" + String.format(Locale.US, "%,.2f", amountCents / 100.0)
    }

    /** Parses user input like "12.50" or "12,50" into cents. Returns null if invalid. */
    fun parseToCents(input: String): Long? {
        val normalized = input.trim().replace(',', '.')
        if (normalized.isEmpty()) return null
        val value = normalized.toDoubleOrNull() ?: return null
        if (value <= 0 || value > 9_999_999_999.0) return null
        return (value * 100).toLong()
    }
}
