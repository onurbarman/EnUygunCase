package com.onurbarman.enuyguncase.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.onurbarman.enuyguncase.data.datasource.local.converter.ListConverter
import com.onurbarman.enuyguncase.data.datasource.local.dao.CartDao
import com.onurbarman.enuyguncase.data.datasource.local.dao.FavoritesDao
import com.onurbarman.enuyguncase.data.datasource.local.dao.OrdersDao
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity

@Database(
    entities = [FavoritesEntity::class, CartEntity::class, OrdersEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(ListConverter::class)
abstract class AppDatabase: RoomDatabase() {
    abstract fun favoritesDao(): FavoritesDao

    abstract fun cartDao(): CartDao

    abstract fun ordersDao(): OrdersDao
}