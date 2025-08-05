package com.onurbarman.enuyguncase.data.repository.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.AppDatabase
import com.onurbarman.enuyguncase.data.datasource.local.dao.FavoritesDao
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.data.repository.local.FavoritesDbRepositoryImpl
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FavoritesDbRepositoryImplTest {
    private val favoritesDao: FavoritesDao = mockk<FavoritesDao>()
    private val appDatabase: AppDatabase = mockk {
        every { favoritesDao() } returns favoritesDao
    }

    private val repository = FavoritesDbRepositoryImpl(
        appDatabase = appDatabase
    )

    @Test
    fun `getProducts emits Loading and Success`() = runTest {
        val mockList = mutableListOf(
            FavoritesEntity(id = 1, title = "Fav A"),
            FavoritesEntity(id = 2, title = "Fav B")
        )
        coEvery { favoritesDao.getFavorites() } returns mockList

        val result = repository.getProducts().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockList), result[1])
    }

    @Test
    fun `getProducts emits Error on exception`() = runTest {
        val exception = RuntimeException("DB failure")
        coEvery { favoritesDao.getFavorites() } throws exception

        val result = repository.getProducts().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertTrue(result[1] is NetworkResult.Error)
        assertEquals(exception, (result[1] as NetworkResult.Error).exception)
    }

    @Test
    fun `getProductById emits Loading and Success`() = runTest {
        val productId = 5L
        val product = FavoritesEntity(id = productId.toInt(), title = "Fav Product")
        coEvery { favoritesDao.getFavoriteById(productId) } returns product

        val result = repository.getProductById(productId).toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(product), result[1])
    }

    @Test
    fun `getProductById emits Error on exception`() = runTest {
        val productId = 10L
        val exception = Exception("Database error")
        coEvery { favoritesDao.getFavoriteById(productId) } throws exception

        val result = repository.getProductById(productId).toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertTrue(result[1] is NetworkResult.Error)
        assertEquals(exception, (result[1] as NetworkResult.Error).exception)
    }

    @Test
    fun `insertProduct returns inserted id`() = runTest {
        val product = FavoritesEntity(id = 0, title = "Insert Me")
        coEvery { favoritesDao.insertProduct(product) } returns 99L

        val result = repository.insertProduct(product)

        assertEquals(99L, result)
        coVerify { favoritesDao.insertProduct(product) }
    }

    @Test
    fun `deleteProduct returns deleted row count`() = runTest {
        val product = FavoritesEntity(id = 1, title = "To Delete")
        coEvery { favoritesDao.deleteProduct(product) } returns 1

        val result = repository.deleteProduct(product)

        assertEquals(1, result)
        coVerify { favoritesDao.deleteProduct(product) }
    }
}