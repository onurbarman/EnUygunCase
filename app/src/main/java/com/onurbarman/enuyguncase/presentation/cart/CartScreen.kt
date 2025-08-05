package com.onurbarman.enuyguncase.presentation.cart

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.core.util.Extensions.showToast
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination

@Composable
fun CartScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: CartViewModel = hiltViewModel()
) {
    val state by viewModel.uiStateCart.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.getCart()
    }

    when {
        state.isLoading -> {
            CircularProgressIndicator(modifier = modifier)
        }

        else -> {
            CartContent(
                modifier = modifier,
                state = state,
                onCheckoutClick = {
                    navController.navigate(AppDestination.Checkout)
                },
                onProductClick = { productId ->
                    navController.navigate(AppDestination.Detail(id = productId))
                },
                onPlusClick = { product ->
                    viewModel.increaseCartProductCount(product)
                },
                onMinusClick = { product ->
                    viewModel.decreaseCartProductCount(product)
                },
                onRemoveClick = { product ->
                    viewModel.deleteCartProduct(product)
                    context.showToast(context.getString(R.string.toast_product_removed_from_cart))
                }
            )
        }
    }
}