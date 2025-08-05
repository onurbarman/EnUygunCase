package com.onurbarman.enuyguncase.data.datasource.remote

import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.ProductResponse
import retrofit2.http.*

/** Created by github.com/im-o on 10/1/2022. */

interface ApiService {

    @GET("products")
    suspend fun getProducts(): ProductResponse

    @GET("products/category/{category}")
    suspend fun getProductsByFilter(
        @Path("category") category: String
    ): ProductResponse

    @GET("products")
    suspend fun getProductsBySort(
        @Query("sortBy") sortBy: String,
        @Query("order") order: String
    ): ProductResponse

    @GET("products/category/{category}")
    suspend fun getProductsByFilterAndSort(
        @Path("category") category: String,
        @Query("sortBy") sortBy: String,
        @Query("order") order: String
    ): ProductResponse

    @GET("products/{id}")
    suspend fun getProduct(
        @Path("id") id: Int
    ): Product

    @GET("products/search")
    suspend fun searchProduct(
        @Query("q") query: String
    ): ProductResponse

    @GET("products/category-list")
    suspend fun getCategories(): Categories
}