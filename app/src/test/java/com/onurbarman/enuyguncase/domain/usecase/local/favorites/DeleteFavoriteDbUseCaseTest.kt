package com.onurbarman.enuyguncase.domain.usecase.local.favorites

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DeleteFavoriteDbUseCaseTest {
    private val favoritesDbRepository: FavoritesDbRepository = mockk()
    private val useCase = DeleteFavoriteDbUseCase(
        favoritesDbRepository
    )

    @Test
    fun `invoke calls deleteProduct on repository and returns result`() = runTest {
        val product = FavoritesEntity(id = 1, title = "Test Product", price = 100.0)
        coEvery { favoritesDbRepository.deleteProduct(product) } returns 1

        val result = useCase(product)

        assertEquals(1, result)
        coVerify(exactly = 1) { favoritesDbRepository.deleteProduct(product) }
    }
}