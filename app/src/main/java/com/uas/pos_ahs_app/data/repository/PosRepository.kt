package com.uas.pos_ahs_app.data.repository

import androidx.room.withTransaction
import com.uas.pos_ahs_app.data.AppDatabase
import com.uas.pos_ahs_app.data.dao.ProductDao
import com.uas.pos_ahs_app.data.dao.TransactionDao
import com.uas.pos_ahs_app.data.dao.TransactionItemDao
import com.uas.pos_ahs_app.data.entity.Product
import com.uas.pos_ahs_app.data.entity.Transaction
import com.uas.pos_ahs_app.data.entity.TransactionItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PosRepository @Inject constructor(
    private val db: AppDatabase,
    private val productDao: ProductDao,
    private val transactionDao: TransactionDao,
    private val transactionItemDao: TransactionItemDao
) {
    // Products
    fun getAllActiveProducts(): Flow<List<Product>> = productDao.getAllActiveProducts()
    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()
    suspend fun getProductById(id: Long): Product? = productDao.getProductById(id)
    suspend fun insertProduct(product: Product): Long = productDao.insert(product)
    suspend fun updateProduct(product: Product) = productDao.update(product)
    suspend fun deleteProduct(product: Product) = productDao.delete(product)
    suspend fun setProductActive(id: Long, isActive: Boolean) = productDao.setProductActive(id, isActive)

    // Transactions
    fun getAllTransactions(): Flow<List<Transaction>> = transactionDao.getAllTransactions()
    fun getTransactionsByDate(startOfDay: Long, endOfDay: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByDate(startOfDay, endOfDay)
    fun getDailyTotal(startOfDay: Long, endOfDay: Long): Flow<Long?> =
        transactionDao.getDailyTotal(startOfDay, endOfDay)

    suspend fun saveTransaction(
        totalAmount: Long,
        paidAmount: Long,
        changeAmount: Long,
        customerName: String,
        items: List<TransactionItem>
    ): Long {
        return db.withTransaction {
            val transaction = Transaction(
                totalAmount = totalAmount,
                paidAmount = paidAmount,
                changeAmount = changeAmount,
                customerName = customerName
            )
            val transactionId = transactionDao.insert(transaction)

            val itemsWithTransactionId = items.map { it.copy(transactionId = transactionId) }
            transactionItemDao.insertAll(itemsWithTransactionId)

            transactionId
        }
    }

    suspend fun deleteTransaction(transactionId: Long) {
        transactionDao.deleteById(transactionId)
    }

    // Transaction Items
    fun getTransactionItems(transactionId: Long): Flow<List<TransactionItem>> =
        transactionItemDao.getItemsByTransactionId(transactionId)
}
