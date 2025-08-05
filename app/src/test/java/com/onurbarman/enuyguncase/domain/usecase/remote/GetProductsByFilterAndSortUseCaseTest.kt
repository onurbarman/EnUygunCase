package com.onurbarman.enuyguncase.domain.usecase.remote

import com.onurbarman.enuyguncase.data.model.ProductResponse
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetProductsByFilterAndSortUseCaseTest {
    private val productRepository: ProductRepository = mockk()
    private val useCase = GetProductsByFilterAndSortUseCase(
        productRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val category = "electronics"
        val sortBy = "price"
        val order = "asc"
        val mockResponse = ProductResponse(
            products = mutableListOf()
        )

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockResponse)
        )

        coEvery {
            productRepository.getProductsByFilterAndSort(category, sortBy, order)
        } returns flow

        val result = useCase(category, sortBy, order).toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockResponse), result[1])
    }
}