package com.onurbarman.enuyguncase.presentation.checkout

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity

data class CheckoutState(
    val isLoading: Boolean = false,
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val order: OrdersEntity? = null
)