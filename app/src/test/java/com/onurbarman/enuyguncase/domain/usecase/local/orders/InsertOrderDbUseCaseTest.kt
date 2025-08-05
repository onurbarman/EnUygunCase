package com.onurbarman.enuyguncase.domain.usecase.local.orders

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class InsertOrderDbUseCaseTest {
    private val ordersDbRepository: OrdersDbRepository = mockk()
    private val useCase = InsertOrderDbUseCase(
        ordersDbRepository
    )

    @Test
    fun `invoke calls insertOrder on repository and returns result`() = runTest {
        val order = OrdersEntity()
        coEvery { ordersDbRepository.insertOrder(order) } returns 1

        val result = useCase(order)

        assertEquals(1, result)
        coVerify(exactly = 1) { ordersDbRepository.insertOrder(order) }
    }
}