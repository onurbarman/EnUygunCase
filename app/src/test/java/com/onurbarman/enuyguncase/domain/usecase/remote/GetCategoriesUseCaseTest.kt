package com.onurbarman.enuyguncase.domain.usecase.remote

import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCategoriesUseCaseTest {
    private val productRepository: ProductRepository = mockk()
    private val useCase = GetCategoriesUseCase(productRepository)

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockCategories = Categories().apply {
            add("electronics")
            add("furniture")
        }

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockCategories)
        )

        coEvery { productRepository.getCategories() } returns flow

        val result = useCase().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockCategories), result[1])
    }
}