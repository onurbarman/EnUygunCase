package com.onurbarman.enuyguncase.domain.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import kotlinx.coroutines.flow.Flow

interface OrdersDbRepository {
    suspend fun getOrders(): Flow<NetworkResult<MutableList<OrdersEntity>>>

    suspend fun insertOrder(order: OrdersEntity): Long

    suspend fun deleteOrder(order: OrdersEntity): Int

}