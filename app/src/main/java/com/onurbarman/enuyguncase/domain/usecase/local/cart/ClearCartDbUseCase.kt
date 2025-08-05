package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import javax.inject.Inject

class ClearCartDbUseCase @Inject constructor(
    private val cartDbRepository: CartDbRepository
) {
    suspend operator fun invoke() = cartDbRepository.clearCart()
}