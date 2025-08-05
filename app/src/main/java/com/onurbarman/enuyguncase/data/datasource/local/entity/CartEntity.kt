package com.onurbarman.enuyguncase.data.datasource.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(tableName = "cart", primaryKeys = ["id"])
data class CartEntity(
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

    @ColumnInfo(name = "count")
    val count: Int? = null
)
