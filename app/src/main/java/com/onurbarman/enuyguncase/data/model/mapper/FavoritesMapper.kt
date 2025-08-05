package com.onurbarman.enuyguncase.data.model.mapper

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.model.Product

object FavoritesMapper {
    fun mapFromProductToFavorite(product: Product) = FavoritesEntity(
        id = product.id ?: 0,
        title = product.title,
        description = product.description,
        price = product.price,
        thumbnail = product.thumbnail
    )
}