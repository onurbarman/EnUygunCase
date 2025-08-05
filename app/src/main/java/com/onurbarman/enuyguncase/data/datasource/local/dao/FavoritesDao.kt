package com.onurbarman.enuyguncase.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity

@Dao
interface FavoritesDao {
    @Query("SELECT * FROM favorites")
    fun getFavorites(): MutableList<FavoritesEntity>

    @Query("SELECT * FROM favorites WHERE id=:id ")
    fun getFavoriteById(id: Long): FavoritesEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: FavoritesEntity): Long

    @Delete
    suspend fun deleteProduct(product: FavoritesEntity): Int
}