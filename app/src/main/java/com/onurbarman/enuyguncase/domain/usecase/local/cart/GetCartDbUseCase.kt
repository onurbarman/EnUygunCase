package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import javax.inject.Inject

class GetCartDbUseCase @Inject constructor(
    private val cartDbRepository: CartDbRepository
) {
    suspend operator fun invoke() = cartDbRepository.getProducts()
}