package com.onurbarman.enuyguncase.domain.usecase.remote

import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import javax.inject.Inject

class GetProductsByFilterUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(category: String) = productRepository.getProductsByFilter(category)
}