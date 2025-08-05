package com.onurbarman.enuyguncase.presentation.favorites

import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity

data class FavoritesState(
    val isLoading: Boolean = false,
    val favoriteProducts: List<FavoritesEntity> = emptyList()
)
