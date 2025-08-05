package com.onurbarman.enuyguncase.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity

@Dao
interface OrdersDao {
    @Query("SELECT * FROM orders")
    fun getOrders(): MutableList<OrdersEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrdersEntity): Long

    @Delete
    suspend fun deleteOrder(order: OrdersEntity): Int
}