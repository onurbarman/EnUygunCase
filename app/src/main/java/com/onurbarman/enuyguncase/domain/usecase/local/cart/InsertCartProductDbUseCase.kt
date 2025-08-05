package com.onurbarman.enuyguncase.domain.usecase.local.cart

import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.domain.repository.local.CartDbRepository
import javax.inject.Inject

class InsertCartProductDbUseCase @Inject constructor(
    private val cartDbRepository: CartDbRepository
) {
    suspend operator fun invoke(product: CartEntity) = cartDbRepository.insertProduct(product)
}