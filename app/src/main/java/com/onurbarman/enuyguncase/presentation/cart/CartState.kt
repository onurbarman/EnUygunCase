package com.onurbarman.enuyguncase.presentation.cart

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity

data class CartState(
    val isLoading: Boolean = false,
    val cart: List<CartEntity>? = null,
    val totalPrice: Double = 0.0
)