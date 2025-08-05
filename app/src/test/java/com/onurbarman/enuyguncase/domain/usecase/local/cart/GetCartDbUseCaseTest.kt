package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCartDbUseCaseTest {
    private val cartDbRepository: CartDbRepository = mockk()
    private val useCase = GetCartDbUseCase(
        cartDbRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockProducts = mutableListOf(
            CartEntity(id = 1, title = "Product A", price = 10.0),
            CartEntity(id = 2, title = "Product B", price = 20.0)
        )

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockProducts)
        )

        coEvery { cartDbRepository.getProducts() } returns flow

        val result = useCase().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockProducts), result[1])
    }
}