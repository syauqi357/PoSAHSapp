package com.uas.pos_ahs_app.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.uas.pos_ahs_app.data.entity.TransactionItem
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionItemDao {

    @Query("SELECT * FROM transaction_items WHERE transactionId = :transactionId")
    fun getItemsByTransactionId(transactionId: Long): Flow<List<TransactionItem>>

    @Insert
    suspend fun insert(item: TransactionItem): Long

    @Insert
    suspend fun insertAll(items: List<TransactionItem>)

    @Query("DELETE FROM transaction_items WHERE transactionId = :transactionId")
    suspend fun deleteByTransactionId(transactionId: Long)
}
