package com.bunseu.whoowesme.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "debts")
data class Debt(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val personName: String,
    val amountCents: Long,
    val currency: String = "USD",
    val isPaid: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
