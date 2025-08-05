package com.onurbarman.enuyguncase.data.repository.remote

import com.onurbarman.enuyguncase.data.datasource.remote.ApiService
import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.ProductResponse
import com.onurbarman.enuyguncase.data.network.NetworkResult
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductRepositoryImplTest {
    private val apiService: ApiService = mockk<ApiService>()

    private val repository = ProductRepositoryImpl(
        apiService = apiService
    )

    @Test
    fun `getProducts should return the correct data`() = runTest {
        // Given
        val expectedResponse = ProductResponse(products = mutableListOf(Product()))
        val expectedNetworkResult = NetworkResult.Success(expectedResponse)

        coEvery { apiService.getProducts() } returns expectedResponse

        // When
        val actualResponse = repository.getProducts().toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertEquals(expectedNetworkResult, actualResponse[1])
    }

    @Test
    fun `getProducts should return error flow when an exception occurs`() = runTest {
        // Given
        val exception = RuntimeException("An error occurred")

        coEvery { apiService.getProducts() } throws exception

        // When
        val actualResponse = repository.getProducts().toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertTrue(actualResponse[1] is NetworkResult.Error)
        Assert.assertEquals(exception, (actualResponse[1] as NetworkResult.Error).exception)
    }

    @Test
    fun `getProduct emits Loading and Success`() = runTest {
        // Given
        val productId = 1
        val mockProduct = Product(id = productId, title = "Test", price = 10.0)
        coEvery { apiService.getProduct(productId) } returns mockProduct

        // When
        val actualResponse = repository.getProduct(productId).toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertEquals(NetworkResult.Success(mockProduct), actualResponse[1])
    }

    @Test
    fun `getProductsByFilter emits Success`() = runTest {
        // Given
        val category = "electronics"
        val mockResponse =
            ProductResponse(products = mutableListOf(), total = 0, skip = 0, limit = 10)
        coEvery { apiService.getProductsByFilter(category) } returns mockResponse

        // When
        val actualResponse = repository.getProductsByFilter(category).toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertEquals(NetworkResult.Success(mockResponse), actualResponse[1])
    }

    @Test
    fun `searchProduct emits Success`() = runTest {
        // Given
        val query = "phone"
        val mockResponse =
            ProductResponse(products = mutableListOf(), total = 1, skip = 0, limit = 10)
        coEvery { apiService.searchProduct(query) } returns mockResponse

        // When
        val actualResponse = repository.searchProduct(query).toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertEquals(NetworkResult.Success(mockResponse), actualResponse[1])
    }

    @Test
    fun `getCategories emits Success`() = runTest {
        // Given
        val mockCategories = Categories().apply {
            add("electronics")
            add("clothing")
        }

        coEvery { apiService.getCategories() } returns mockCategories

        // When
        val actualResponse = repository.getCategories().toList()

        // Then
        Assert.assertEquals(NetworkResult.Loading, actualResponse[0])
        Assert.assertEquals(NetworkResult.Success(mockCategories), actualResponse[1])
    }
}