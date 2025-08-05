package com.onurbarman.enuyguncase.domain.usecase.local.orders

import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import javax.inject.Inject

class GetOrdersDbUseCase @Inject constructor(
    private val ordersDbRepository: OrdersDbRepository
) {
    suspend operator fun invoke() = ordersDbRepository.getOrders()
}