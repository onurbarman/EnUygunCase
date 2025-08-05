package com.onurbarman.enuyguncase.presentation.detail

import com.onurbarman.enuyguncase.data.model.Product

data class DetailState(
    val isLoading: Boolean = false,
    val isFavorite: Boolean = false,
    val product: Product? = null
)