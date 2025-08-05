package com.onurbarman.enuyguncase.data.repository.local

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class FavoritesDbRepositoryImpl @Inject constructor(
    private val appDatabase: AppDatabase
): FavoritesDbRepository {

    override suspend fun getProducts(): Flow<NetworkResult<MutableList<FavoritesEntity>>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = appDatabase.favoritesDao().getFavorites()
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getProductById(id: Long): Flow<NetworkResult<FavoritesEntity?>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = appDatabase.favoritesDao().getFavoriteById(id)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun insertProduct(product: FavoritesEntity): Long {
        return appDatabase.favoritesDao().insertProduct(product)
    }

    override suspend fun deleteProduct(product: FavoritesEntity): Int {
        return appDatabase.favoritesDao().deleteProduct(product)
    }
}