package com.onurbarman.enuyguncase.presentation.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.orders.GetOrdersDbUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrdersViewModel @Inject constructor(
    private val getOrdersDbUseCase: GetOrdersDbUseCase
): ViewModel() {
    private val _uiStateOrders = MutableStateFlow(OrdersState())
    val uiStateOrders: StateFlow<OrdersState> = _uiStateOrders

    fun getOrders() {
        viewModelScope.launch {
            getOrdersDbUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetOrdersResult)
        }
    }

    private fun onGetOrdersResult(result: NetworkResult<MutableList<OrdersEntity>>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateOrders.value = _uiStateOrders.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateOrders.value = _uiStateOrders.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateOrders.value = _uiStateOrders.value.copy(
                    isLoading = false,
                    orders = result.data
                )
            }
        }
    }
}