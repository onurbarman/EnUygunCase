package com.onurbarman.enuyguncase.domain.usecase.local.orders

import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.domain.repository.local.OrdersDbRepository
import javax.inject.Inject

class InsertOrderDbUseCase @Inject constructor(
    private val ordersDbRepository: OrdersDbRepository
) {
    suspend operator fun invoke(order: OrdersEntity) = ordersDbRepository.insertOrder(order)
}