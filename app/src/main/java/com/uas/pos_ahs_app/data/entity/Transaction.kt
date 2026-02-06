package com.uas.pos_ahs_app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val totalAmount: Long,
    val paidAmount: Long,
    val changeAmount: Long,
    val customerName: String = ""
)
