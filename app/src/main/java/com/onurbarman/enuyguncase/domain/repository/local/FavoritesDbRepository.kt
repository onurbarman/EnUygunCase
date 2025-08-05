package com.onurbarman.enuyguncase.domain.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import kotlinx.coroutines.flow.Flow

interface FavoritesDbRepository {
    suspend fun getProducts(): Flow<NetworkResult<MutableList<FavoritesEntity>>>

    suspend fun getProductById(id: Long): Flow<NetworkResult<FavoritesEntity?>>

    suspend fun insertProduct(product: FavoritesEntity): Long

    suspend fun deleteProduct(product: FavoritesEntity): Int

}