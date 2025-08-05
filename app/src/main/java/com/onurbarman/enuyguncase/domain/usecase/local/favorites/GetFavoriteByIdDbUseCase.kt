package com.onurbarman.enuyguncase.domain.usecase.local.favorites

import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import javax.inject.Inject

class GetFavoriteByIdDbUseCase @Inject constructor(
    private val favoritesDbRepository: FavoritesDbRepository
) {
    suspend operator fun invoke(id: Long) = favoritesDbRepository.getProductById(id)
}