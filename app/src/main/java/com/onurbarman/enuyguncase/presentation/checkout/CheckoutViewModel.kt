package com.onurbarman.enuyguncase.presentation.checkout

import androidx.annotation.VisibleForTesting
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.cart.ClearCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.GetCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.orders.InsertOrderDbUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val insertOrderDbUseCase: InsertOrderDbUseCase,
    private val getCartDbUseCase: GetCartDbUseCase,
    private val clearCartDbUseCase: ClearCartDbUseCase
): ViewModel() {
    @VisibleForTesting
    val _uiStateCheckout = MutableStateFlow(CheckoutState())
    val uiStateCheckout: StateFlow<CheckoutState> = _uiStateCheckout

    fun checkout() {
        uiStateCheckout.value.order?.let { order ->
            viewModelScope.launch {
                insertOrderDbUseCase(order)
            }

            viewModelScope.launch(Dispatchers.IO) {
                clearCartDbUseCase()
            }
        }
    }

    fun getCart() {
        viewModelScope.launch {
            getCartDbUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetCartResult)
        }
    }

    fun updateName(name: String) {
        _uiStateCheckout.value = _uiStateCheckout.value.copy(name = name)
    }

    fun updateEmail(email: String) {
        _uiStateCheckout.value = _uiStateCheckout.value.copy(email = email)
    }

    fun updatePhone(phone: String) {
        _uiStateCheckout.value = _uiStateCheckout.value.copy(phone = phone)
    }

    private fun onGetCartResult(result: NetworkResult<MutableList<CartEntity>>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateCheckout.value = _uiStateCheckout.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateCheckout.value = _uiStateCheckout.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                val order = OrdersEntity(
                    products = result.data.map { it.title.orEmpty() + " x${it.count}" },
                    totalPrice = result.data.sumOf { (it.price ?: 0.0) * (it.count ?: 1) }
                )

                _uiStateCheckout.value = _uiStateCheckout.value.copy(
                    isLoading = false,
                    order = order
                )
            }
        }
    }
}