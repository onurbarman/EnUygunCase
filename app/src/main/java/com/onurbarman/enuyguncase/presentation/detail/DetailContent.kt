package com.onurbarman.enuyguncase.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.presentation.detail.view.ImageSliderView
import com.onurbarman.enuyguncase.presentation.detail.view.TitleView

@Composable
fun DetailContent(
    state: DetailState,
    onFavoriteClick: (Product) -> Unit,
    onAddToCartClick: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        val favoriteImage: ImageVector = if (state.isFavorite) {
            Icons.Default.Favorite
        } else {
            Icons.Default.FavoriteBorder
        }

        state.product?.images?.let { images ->
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                ImageSliderView(
                    images = images,
                    modifier = Modifier.fillMaxWidth()
                )

                IconButton(
                    onClick = {
                        onFavoriteClick(state.product)
                    },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = favoriteImage,
                        contentDescription = stringResource(R.string.content_description_favorite_icon),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

        }

        Spacer(Modifier.height(16.dp))

        TitleView(
            title = state.product?.title.orEmpty(),
            price = state.product?.price.toString(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = state.product?.description.orEmpty(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.weight(1f))

        state.product?.let {
            Button(
                onClick = { onAddToCartClick(state.product) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Text(
                    text = stringResource(R.string.button_title_add_to_cart),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}