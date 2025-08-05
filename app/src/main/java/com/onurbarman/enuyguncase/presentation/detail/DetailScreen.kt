package com.onurbarman.enuyguncase.presentation.detail

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.core.util.Extensions.showToast

@Composable
fun DetailScreen(
    id: Int,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.uiStateProduct.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.getProduct(id)
    }

    LaunchedEffect(Unit) {
        viewModel.getFavoriteById(id.toLong())
    }

    when {
        state.isLoading -> {
            CircularProgressIndicator(modifier = modifier)
        }

        else -> {
            DetailContent(
                modifier = modifier,
                state = state,
                onFavoriteClick = { product ->
                    if (state.isFavorite) {
                        viewModel.deleteFavorite(product)
                        context.showToast(context.getString(R.string.toast_product_removed_from_favorites))
                    } else {
                        viewModel.insertFavorite(product)
                        context.showToast(context.getString(R.string.toast_product_added_to_favorites))
                    }
                },
                onAddToCartClick = { product ->
                    viewModel.insertCartProduct(product)
                    context.showToast(context.getString(R.string.toast_product_added_to_cart))
                }
            )
        }
    }
}