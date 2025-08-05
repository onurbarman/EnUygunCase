package com.onurbarman.enuyguncase.presentation.cart

import androidx.annotation.VisibleForTesting
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.cart.DeleteCartProductDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.GetCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.InsertCartProductDbUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val getCartDbUseCase: GetCartDbUseCase,
    private val insertCartProductDbUseCase: InsertCartProductDbUseCase,
    private val deleteCartProductDbUseCase: DeleteCartProductDbUseCase
): ViewModel() {

    @VisibleForTesting
    val _uiStateCart = MutableStateFlow(CartState())
    val uiStateCart: StateFlow<CartState> = _uiStateCart

    fun getCart() {
        viewModelScope.launch {
            getCartDbUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetCartResult)
        }
    }

    fun deleteCartProduct(product: CartEntity) {
        viewModelScope.launch {
            deleteCartProductDbUseCase(product)
            getCart()
        }
    }

    fun increaseCartProductCount(product: CartEntity) {
        val productCount = uiStateCart.value.cart?.first { it.id == product.id }?.count ?: 1
        val updatedProductCount = productCount + 1

        viewModelScope.launch {
            insertCartProductDbUseCase(product.copy(count = updatedProductCount))
            getCart()
        }
    }

    fun decreaseCartProductCount(product: CartEntity) {
        val productCount = uiStateCart.value.cart?.first { it.id == product.id }?.count ?: 1

        if (productCount <= 1) {
            return
        }

        val updatedProductCount = productCount - 1

        viewModelScope.launch {
            insertCartProductDbUseCase(product.copy(count = updatedProductCount))
            getCart()
        }
    }

    private fun onGetCartResult(result: NetworkResult<MutableList<CartEntity>>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateCart.value = _uiStateCart.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateCart.value = _uiStateCart.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateCart.value = _uiStateCart.value.copy(
                    isLoading = false,
                    cart = result.data,
                    totalPrice = result.data.sumOf { (it.price ?: 0.0) * (it.count ?: 1) }
                )
            }
        }
    }
}