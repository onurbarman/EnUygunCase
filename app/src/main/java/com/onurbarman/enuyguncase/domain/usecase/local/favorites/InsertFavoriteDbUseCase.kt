package com.onurbarman.enuyguncase.domain.usecase.local.favorites

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.domain.repository.local.FavoritesDbRepository
import javax.inject.Inject

class InsertFavoriteDbUseCase @Inject constructor(
    private val favoritesDbRepository: FavoritesDbRepository
) {
    suspend operator fun invoke(product: FavoritesEntity) = favoritesDbRepository.insertProduct(product)
}