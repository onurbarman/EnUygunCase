package com.onurbarman.enuyguncase.presentation.orders

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity

data class OrdersState(
    val isLoading: Boolean = false,
    val orders: List<OrdersEntity> = emptyList()
)
