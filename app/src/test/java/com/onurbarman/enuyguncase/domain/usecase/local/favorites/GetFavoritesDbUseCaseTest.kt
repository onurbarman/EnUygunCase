package com.onurbarman.enuyguncase.domain.usecase.local.favorites

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetFavoritesDbUseCaseTest {
    private val favoritesDbRepository: FavoritesDbRepository = mockk()
    private val useCase = GetFavoritesDbUseCase(
        favoritesDbRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockProducts = mutableListOf(
            FavoritesEntity(id = 1, title = "Product A", price = 10.0),
            FavoritesEntity(id = 2, title = "Product B", price = 20.0)
        )

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockProducts)
        )

        coEvery { favoritesDbRepository.getProducts() } returns flow

        val result = useCase().toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockProducts), result[1])
    }
}