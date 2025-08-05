package com.onurbarman.enuyguncase.presentation.favorites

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
fun FavoritesScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val state by viewModel.uiStateFavorites.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.getFavorites()
    }

    when {
        state.isLoading -> {
            CircularProgressIndicator()
        }

        else -> {
            FavoritesContent(
                modifier = modifier,
                state = state,
                onFavoriteClick = { product ->
                    viewModel.deleteFavorite(product)
                    context.showToast(context.getString(R.string.toast_product_removed_from_favorites))
                },
                onAddToCartClick = { product ->
                    viewModel.insertCartProduct(product)
                    context.showToast(context.getString(R.string.toast_product_added_to_cart))
                },
                onProductClick = { product ->
                    if (product.id != null) {
                        navController.navigate(AppDestination.Detail(product.id))
                    }
                }
            )
        }
    }
}