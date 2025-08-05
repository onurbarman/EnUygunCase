package com.onurbarman.enuyguncase.domain.usecase.remote

import com.onurbarman.enuyguncase.domain.repository.remote.ProductRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke() = productRepository.getCategories()
}