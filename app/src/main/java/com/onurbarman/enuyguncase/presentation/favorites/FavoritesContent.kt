package com.onurbarman.enuyguncase.presentation.favorites

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.presentation.favorites.view.FavoriteProductView

@Composable
fun FavoritesContent(
    state: FavoritesState,
    onFavoriteClick: (FavoritesEntity) -> Unit,
    onAddToCartClick: (FavoritesEntity) -> Unit,
    onProductClick: (FavoritesEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    state.favoriteProducts.let { products ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier
                .fillMaxSize()
                .padding(12.dp),
            contentPadding = PaddingValues(4.dp)
        ) {
            items(
                count = products.size,
                key = { index -> products[index].id ?: -1 }
            ) { index ->
                val product = products[index]

                FavoriteProductView(
                    modifier = Modifier,
                    product = product,
                    onFavoriteClick = { onFavoriteClick(product) },
                    onAddToCartClick = { onAddToCartClick(product) },
                    onProductClick = { onProductClick(product) }
                )
            }
        }
    }
}