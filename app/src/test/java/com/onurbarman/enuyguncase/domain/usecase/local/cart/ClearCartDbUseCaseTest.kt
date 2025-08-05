package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ClearCartDbUseCaseTest {
    private val cartDbRepository: CartDbRepository = mockk()
    private val useCase = ClearCartDbUseCase(
        cartDbRepository
    )

    @Test
    fun `invoke calls clearCart on repository`() = runTest {
        coEvery { cartDbRepository.clearCart() } just Runs

        useCase()

        coVerify(exactly = 1) { cartDbRepository.clearCart() }
    }
}