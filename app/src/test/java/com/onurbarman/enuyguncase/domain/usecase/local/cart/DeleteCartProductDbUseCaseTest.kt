package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DeleteCartProductDbUseCaseTest {
    private val cartDbRepository: CartDbRepository = mockk()
    private val useCase = DeleteCartProductDbUseCase(
        cartDbRepository
    )

    @Test
    fun `invoke calls deleteProduct on repository and returns result`() = runTest {
        val product = CartEntity(id = 1, title = "Test Product", price = 100.0)
        coEvery { cartDbRepository.deleteProduct(product) } returns 1

        val result = useCase(product)

        assertEquals(1, result)
        coVerify(exactly = 1) { cartDbRepository.deleteProduct(product) }
    }
}