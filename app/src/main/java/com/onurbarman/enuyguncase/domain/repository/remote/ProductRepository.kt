package com.onurbarman.enuyguncase.domain.repository.remote

import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.ProductResponse
import com.onurbarman.enuyguncase.data.network.NetworkResult
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProducts(): Flow<NetworkResult<ProductResponse>>

    suspend fun getProductsByFilter(category: String): Flow<NetworkResult<ProductResponse>>

    suspend fun getProductsBySort(sortBy: String, order: String): Flow<NetworkResult<ProductResponse>>

    suspend fun getProductsByFilterAndSort(
        category: String,
        sortBy: String,
        order: String
    ): Flow<NetworkResult<ProductResponse>>

    suspend fun getProduct(id: Int): Flow<NetworkResult<Product>>

    suspend fun searchProduct(query: String): Flow<NetworkResult<ProductResponse>>

    suspend fun getCategories(): Flow<NetworkResult<Categories>>
}