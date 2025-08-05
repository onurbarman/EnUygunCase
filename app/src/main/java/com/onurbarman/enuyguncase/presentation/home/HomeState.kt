package com.onurbarman.enuyguncase.presentation.home

import com.onurbarman.enuyguncase.data.model.Product

data class HomeState(
    val isLoading: Boolean = false,
    val products: List<Product>? = emptyList(),
    val query: String = "",
    val categories: List<String> = emptyList(),
    val filter: String? = null,
    val sort: Pair<String, String>? = null
)