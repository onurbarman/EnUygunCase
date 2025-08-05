package com.onurbarman.enuyguncase.data.model.mapper

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.model.Product

object CartMapper {
    fun mapFromProductToCart(product: Product, count: Int) = CartEntity(
        id = product.id ?: 0,
        title = product.title,
        description = product.description,
        price = product.price,
        thumbnail = product.thumbnail,
        count = count
    )
}