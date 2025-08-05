package com.onurbarman.enuyguncase.data.repository.remote

import com.onurbarman.enuyguncase.data.datasource.remote.ApiService
import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.ProductResponse
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): ProductRepository {
    override suspend fun getProducts(): Flow<NetworkResult<ProductResponse>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getProducts()
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getProductsByFilter(
        category: String
    ): Flow<NetworkResult<ProductResponse>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getProductsByFilter(category)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getProductsBySort(
        sortBy: String,
        order: String
    ): Flow<NetworkResult<ProductResponse>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getProductsBySort(sortBy, order)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getProductsByFilterAndSort(
        category: String,
        sortBy: String,
        order: String
    ): Flow<NetworkResult<ProductResponse>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getProductsByFilterAndSort(category, sortBy, order)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getProduct(id: Int): Flow<NetworkResult<Product>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getProduct(id)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun searchProduct(query: String): Flow<NetworkResult<ProductResponse>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.searchProduct(query)
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

    override suspend fun getCategories(): Flow<NetworkResult<Categories>> = flow {
        emit(NetworkResult.Loading)
        try {
            val result = apiService.getCategories()
            emit(NetworkResult.Success(result))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e))
        }
    }

}