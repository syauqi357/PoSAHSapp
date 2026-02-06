package com.uas.pos_ahs_app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.uas.pos_ahs_app.data.entity.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getTransactionById(id: Long): Transaction?

    @Query("SELECT * FROM transactions WHERE timestamp BETWEEN :startOfDay AND :endOfDay ORDER BY timestamp DESC")
    fun getTransactionsByDate(startOfDay: Long, endOfDay: Long): Flow<List<Transaction>>

    @Query("SELECT SUM(totalAmount) FROM transactions WHERE timestamp BETWEEN :startOfDay AND :endOfDay")
    fun getDailyTotal(startOfDay: Long, endOfDay: Long): Flow<Long?>

    @Insert
    suspend fun insert(transaction: Transaction): Long

    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteById(id: Long)
}
