package com.onurbarman.enuyguncase.domain.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import kotlinx.coroutines.flow.Flow

interface CartDbRepository {
    suspend fun getProducts(): Flow<NetworkResult<MutableList<CartEntity>>>

    suspend fun clearCart()

    suspend fun insertProduct(product: CartEntity): Long

    suspend fun deleteProduct(product: CartEntity): Int

}