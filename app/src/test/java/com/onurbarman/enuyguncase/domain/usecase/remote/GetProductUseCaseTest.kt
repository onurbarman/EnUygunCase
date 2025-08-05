package com.onurbarman.enuyguncase.domain.usecase.remote

import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetProductUseCaseTest {
    private val productRepository: ProductRepository = mockk()
    private val useCase = GetProductUseCase(
        productRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockResponse = Product()

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockResponse)
        )

        coEvery {
            productRepository.getProduct(1)
        } returns flow

        val result = useCase(1).toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockResponse), result[1])
    }
}