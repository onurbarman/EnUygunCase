package com.onurbarman.enuyguncase.presentation.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.presentation.cart.view.CartProductView

@Composable
fun CartContent(
    state: CartState,
    onCheckoutClick: () -> Unit,
    onProductClick: (Int) -> Unit,
    onPlusClick: (CartEntity) -> Unit,
    onMinusClick: (CartEntity) -> Unit,
    onRemoveClick: (CartEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        state.cart?.let { products ->
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(
                    count = products.size,
                    key = { index -> products[index].id ?: -1 }
                ) { index ->
                    val product = products[index]

                    CartProductView(
                        modifier = Modifier,
                        product = product,
                        onProductClick = { onProductClick(product.id ?: -1) },
                        onPlusClick = { onPlusClick(product) },
                        onMinusClick = { onMinusClick(product) },
                        onRemoveClick = { onRemoveClick(product) }
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                stringResource(R.string.price_label),
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                state.totalPrice.toString(),
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { onCheckoutClick() },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = MaterialTheme.shapes.large
        ) {
            Text(
                text = stringResource(R.string.button_title_checkout),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}