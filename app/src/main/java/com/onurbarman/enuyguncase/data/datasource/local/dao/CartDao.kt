package com.onurbarman.enuyguncase.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity

@Dao
interface CartDao {
    @Query("SELECT * FROM cart")
    fun getProducts(): MutableList<CartEntity>

    @Query("DELETE FROM cart")
    fun clearCart()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: CartEntity): Long

    @Delete
    suspend fun deleteProduct(product: CartEntity): Int
}