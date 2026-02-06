package com.uas.pos_ahs_app.di

import android.content.Context
import androidx.room.Room
import com.uas.pos_ahs_app.data.AppDatabase
import com.uas.pos_ahs_app.data.dao.ProductDao
import com.uas.pos_ahs_app.data.dao.TransactionDao
import com.uas.pos_ahs_app.data.dao.TransactionItemDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "pos_ahs_database"
        ).addMigrations(AppDatabase.MIGRATION_1_2).build()
    }

    @Provides
    fun provideProductDao(database: AppDatabase): ProductDao = database.productDao()

    @Provides
    fun provideTransactionDao(database: AppDatabase): TransactionDao = database.transactionDao()

    @Provides
    fun provideTransactionItemDao(database: AppDatabase): TransactionItemDao = database.transactionItemDao()
}
