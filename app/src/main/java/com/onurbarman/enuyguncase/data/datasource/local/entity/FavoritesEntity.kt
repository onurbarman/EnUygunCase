package com.onurbarman.enuyguncase.data.datasource.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(tableName = "favorites", primaryKeys = ["id"])
data class FavoritesEntity(
    @ColumnInfo(name = "id")
    val id: Int? = null,

    @ColumnInfo(name = "title")
    val title: String? = null,

    @ColumnInfo(name = "description")
    val description: String? = null,

    @ColumnInfo(name = "price")
    val price: Double? = null,

    @ColumnInfo(name = "thumbnail")
    val thumbnail: String? = null,

    @ColumnInfo(name = "isFavorite")
    var isFavorite: Boolean? = null
)
