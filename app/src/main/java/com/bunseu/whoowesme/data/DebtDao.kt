package com.bunseu.whoowesme.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DebtDao {

    @Query("SELECT * FROM debts WHERE isPaid = 0 ORDER BY createdAt DESC")
    fun getUnpaidDebts(): Flow<List<Debt>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(debt: Debt): Long

    @Query("UPDATE debts SET isPaid = 1 WHERE id = :id")
    suspend fun markPaid(id: Long)
}
