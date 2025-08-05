package com.onurbarman.enuyguncase.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.data.model.mapper.CartMapper.mapFromProductToCart
import com.onurbarman.enuyguncase.data.model.mapper.FavoritesMapper.mapFromProductToFavorite
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.cart.InsertCartProductDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.favorites.DeleteFavoriteDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.favorites.GetFavoriteByIdDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.favorites.InsertFavoriteDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.GetProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getProductUseCase: GetProductUseCase,
    private val insertFavoriteDbUseCase: InsertFavoriteDbUseCase,
    private val deleteFavoriteDbUseCase: DeleteFavoriteDbUseCase,
    private val insertCartProductDbUseCase: InsertCartProductDbUseCase,
    private val getFavoriteByIdDbUseCase: GetFavoriteByIdDbUseCase
): ViewModel() {
    private val _uiStateProduct = MutableStateFlow(DetailState())
    val uiStateProduct: StateFlow<DetailState> = _uiStateProduct

    fun getProduct(id: Int) {
        viewModelScope.launch {
            getProductUseCase(id)
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductResult)
        }
    }

    fun getFavoriteById(id: Long) {
        viewModelScope.launch {
            getFavoriteByIdDbUseCase(id)
                .flowOn(Dispatchers.IO)
                .collect(::onGetFavoriteByIdResult)
        }
    }

    fun insertFavorite(product: Product) {
        viewModelScope.launch {
            insertFavoriteDbUseCase(mapFromProductToFavorite(product))
            _uiStateProduct.value = _uiStateProduct.value.copy(isFavorite = true)
        }
    }

    fun deleteFavorite(product: Product) {
        viewModelScope.launch {
            deleteFavoriteDbUseCase(mapFromProductToFavorite(product))
            _uiStateProduct.value = _uiStateProduct.value.copy(isFavorite = false)
        }
    }

    fun insertCartProduct(product: Product) {
        viewModelScope.launch {
            insertCartProductDbUseCase(mapFromProductToCart(product, count = 1))
        }
    }

    private fun onGetProductResult(result: NetworkResult<Product>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(
                    isLoading = false,
                    product = result.data
                )
            }
        }
    }

    private fun onGetFavoriteByIdResult(result: NetworkResult<FavoritesEntity?>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(
                    isLoading = false,
                    isFavorite = result.data != null
                )
            }
        }
    }
}