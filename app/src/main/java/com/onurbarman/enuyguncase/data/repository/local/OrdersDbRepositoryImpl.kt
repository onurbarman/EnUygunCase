package com.onurbarman.enuyguncase.data.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class OrdersDbRepositoryImpl @Inject constructor(
    private val appDatabase: AppDatabase
): OrdersDbRepository {
    override suspend fun getOrders(): Flow<NetworkResult<MutableList<OrdersEntity>>> = flow{
        emit(NetworkResult.Loading)
        try {
            val result = appDatabase.ordersDao().getOrders()
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun insertOrder(order: OrdersEntity): Long {
        return appDatabase.ordersDao().insertOrder(order)
    }

    override suspend fun deleteOrder(order: OrdersEntity): Int {
        return appDatabase.ordersDao().deleteOrder(order)
    }
}