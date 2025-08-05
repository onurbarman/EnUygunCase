package com.onurbarman.enuyguncase.data.datasource.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrdersEntity(
    @PrimaryKey(true)
    val id: Int = 0,

    @ColumnInfo(name = "products")
    val products: List<String> = emptyList(),

    @ColumnInfo(name = "totalPrice")
    val totalPrice: Double? = null
)
