package com.uas.pos_ahs_app.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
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
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun transactionDao(): TransactionDao
    abstract fun transactionItemDao(): TransactionItemDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE transactions ADD COLUMN customerName TEXT NOT NULL DEFAULT ''")
            }
        }
    }
}
