package com.uas.pos_ahs_app.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.uas.pos_ahs_app.data.dao.ProductDao
import com.uas.pos_ahs_app.data.dao.TransactionDao
import com.uas.pos_ahs_app.data.dao.TransactionItemDao
import com.uas.pos_ahs_app.data.entity.Product
import com.uas.pos_ahs_app.data.entity.Transaction
import com.uas.pos_ahs_app.data.entity.TransactionItem

@Database(
    entities = [
        Product::class,
        Transaction::class,
        TransactionItem::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun transactionDao(): TransactionDao
    abstract fun transactionItemDao(): TransactionItemDao
}
