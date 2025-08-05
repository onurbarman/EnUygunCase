package com.onurbarman.enuyguncase.data.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CartDbRepositoryImpl @Inject constructor(
    private val appDatabase: AppDatabase
): CartDbRepository {
    override suspend fun getProducts(): Flow<NetworkResult<MutableList<CartEntity>>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = appDatabase.cartDao().getProducts()
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun clearCart() {
        appDatabase.cartDao().clearCart()
    }

    override suspend fun insertProduct(product: CartEntity): Long {
        return appDatabase.cartDao().insertProduct(product)
    }

    override suspend fun deleteProduct(product: CartEntity): Int {
        return appDatabase.cartDao().deleteProduct(product)
    }
}