package com.onurbarman.enuyguncase.data.repository.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.dao.OrdersDao
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.data.repository.local.OrdersDbRepositoryImpl
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OrdersDbRepositoryImplTest {
    private val ordersDao: OrdersDao = mockk<OrdersDao>()
    private val appDatabase: AppDatabase = mockk {
        every { ordersDao() } returns ordersDao
    }

    private val repository = OrdersDbRepositoryImpl(
        appDatabase = appDatabase
    )

    @Test
    fun `getOrders emits Loading and Success`() = runTest {
        val mockOrders = mutableListOf(
            OrdersEntity(id = 1, products = listOf()),
            OrdersEntity(id = 2, products = listOf())
        )
        coEvery { ordersDao.getOrders() } returns mockOrders

        val result = repository.getOrders().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockOrders), result[1])
    }

    @Test
    fun `getOrders emits Error on exception`() = runTest {
        val exception = RuntimeException("DB failed")
        coEvery { ordersDao.getOrders() } throws exception

        val result = repository.getOrders().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertTrue(result[1] is NetworkResult.Error)
        assertEquals(exception, (result[1] as NetworkResult.Error).exception)
    }

    @Test
    fun `insertOrder returns inserted id`() = runTest {
        val order = OrdersEntity(id = 0, products = listOf())
        coEvery { ordersDao.insertOrder(order) } returns 10L

        val result = repository.insertOrder(order)

        assertEquals(10L, result)
        coVerify { ordersDao.insertOrder(order) }
    }

    @Test
    fun `deleteOrder returns deleted row count`() = runTest {
        val order = OrdersEntity(id = 1, products = listOf())
        coEvery { ordersDao.deleteOrder(order) } returns 1

        val result = repository.deleteOrder(order)

        assertEquals(1, result)
        coVerify { ordersDao.deleteOrder(order) }
    }
}