package com.onurbarman.enuyguncase.domain.usecase.local.orders

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetOrdersDbUseCaseTest {
    private val ordersDbRepository: OrdersDbRepository = mockk()

    private val useCase = GetOrdersDbUseCase(
        ordersDbRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockOrders = mutableListOf(
            OrdersEntity(id = 1),
            OrdersEntity(id = 2)
        )

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockOrders)
        )

        coEvery { ordersDbRepository.getOrders() } returns flow

        val result = useCase().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockOrders), result[1])
    }
}