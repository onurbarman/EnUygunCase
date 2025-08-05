package com.onurbarman.enuyguncase.data.repository.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.dao.CartDao
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.data.repository.local.CartDbRepositoryImpl
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CartDbRepositoryImplTest {
    private val cartDao: CartDao = mockk<CartDao>()
    private val appDatabase: AppDatabase = mockk {
        every { cartDao() } returns cartDao
    }

    private val repository = CartDbRepositoryImpl(
        appDatabase = appDatabase
    )

    @Test
    fun `getProducts emits Loading and Success`() = runTest {
        val mockProducts = mutableListOf(
            CartEntity(id = 1, title = "Product A", price = 100.0),
            CartEntity(id = 2, title = "Product B", price = 150.0)
        )

        coEvery { cartDao.getProducts() } returns mockProducts

        val result = repository.getProducts().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockProducts), result[1])
    }

    @Test
    fun `getProducts emits Error on exception`() = runTest {
        val exception = RuntimeException("DB error")
        coEvery { cartDao.getProducts() } throws exception

        val result = repository.getProducts().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertTrue(result[1] is NetworkResult.Error)
        assertEquals(exception, (result[1] as NetworkResult.Error).exception)
    }

    @Test
    fun `insertProduct returns inserted id`() = runTest {
        val product = CartEntity(id = 0, title = "Test", price = 10.0)
        coEvery { cartDao.insertProduct(product) } returns 42L

        val result = repository.insertProduct(product)

        assertEquals(42L, result)
        coVerify { cartDao.insertProduct(product) }
    }

    @Test
    fun `deleteProduct returns deleted row count`() = runTest {
        val product = CartEntity(id = 1, title = "Test", price = 20.0)
        coEvery { cartDao.deleteProduct(product) } returns 1

        val result = repository.deleteProduct(product)

        assertEquals(1, result)
        coVerify { cartDao.deleteProduct(product) }
    }

    @Test
    fun `clearCart calls DAO method`() = runTest {
        coEvery { cartDao.clearCart() } just Runs

        repository.clearCart()

        coVerify { cartDao.clearCart() }
    }
}