package com.onurbarman.enuyguncase.presentation.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.presentation.orders.view.OrderView

@Composable
fun OrdersContent(
    state: OrdersState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
        .fillMaxWidth()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(state.orders.size) { index ->
            val order = state.orders[index]

            OrderView(
                modifier = Modifier.fillMaxWidth(),
                products = order.products,
                totalPrice = order.totalPrice.toString()
            )
        }
    }
}