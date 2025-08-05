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

class GetFavoriteByIdDbUseCaseTest {
    private val favoritesDbRepository: FavoritesDbRepository = mockk()

    private val useCase = GetFavoriteByIdDbUseCase(
        favoritesDbRepository
    )

    @Test
    fun `invoke emits Loading and Success`() = runTest {
        val mockProduct = FavoritesEntity(id = 1, title = "Product A", price = 10.0)

        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockProduct)
        )

        coEvery { favoritesDbRepository.getProductById(1) } returns flow

        val result = useCase(1).toList()

        assertEquals(NetworkResult.Loading, result[0])
        assertEquals(NetworkResult.Success(mockProduct), result[1])
    }
}