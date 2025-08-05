package com.onurbarman.enuyguncase.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.mapper.CartMapper.mapFromProductToCart
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.cart.InsertCartProductDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.favorites.DeleteFavoriteDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.favorites.GetFavoritesDbUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoritesDbUseCase: GetFavoritesDbUseCase,
    private val deleteFavoriteDbUseCase: DeleteFavoriteDbUseCase,
    private val insertCartProductDbUseCase: InsertCartProductDbUseCase
): ViewModel() {
    private val _uiStateFavorites = MutableStateFlow(FavoritesState())
    val uiStateFavorites: StateFlow<FavoritesState> = _uiStateFavorites

    fun getFavorites() {
        viewModelScope.launch {
            getFavoritesDbUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetFavoritesResult)
        }

    }

    fun deleteFavorite(product: FavoritesEntity) {
        viewModelScope.launch {
            deleteFavoriteDbUseCase(product)
            getFavorites()
        }
    }

    fun insertCartProduct(product: FavoritesEntity) {
        val cartProduct = Product(
            id = product.id,
            title = product.title,
            description = product.description,
            price = product.price,
            thumbnail = product.thumbnail
        )

        viewModelScope.launch {
            insertCartProductDbUseCase(mapFromProductToCart(cartProduct, count = 1))
        }
    }

    private fun onGetFavoritesResult(result: NetworkResult<MutableList<FavoritesEntity>>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateFavorites.value = _uiStateFavorites.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateFavorites.value = _uiStateFavorites.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateFavorites.value = _uiStateFavorites.value.copy(
                    isLoading = false,
                    favoriteProducts = result.data
                )
            }
        }
    }
}