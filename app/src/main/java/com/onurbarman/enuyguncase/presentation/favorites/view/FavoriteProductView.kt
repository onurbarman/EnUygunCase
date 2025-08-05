package com.onurbarman.enuyguncase.presentation.favorites.view

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import coil3.request.bitmapConfig
import coil3.request.crossfade
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.data.datasource.local.entity.FavoritesEntity
import com.onurbarman.enuyguncase.ui.theme.EnUygunCaseTheme

@Composable
fun FavoriteProductView(
    product: FavoritesEntity,
    onFavoriteClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    onProductClick: () -> Unit,
    modifier: Modifier = Modifier,

) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onSecondary
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier
            .padding(8.dp)
            .defaultMinSize()
            .clickable {
                onProductClick()
            }
    ) {
        Column(modifier = modifier.defaultMinSize()) {
            Box(
                modifier = Modifier.height(180.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                SubcomposeAsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(product.thumbnail)
                        .crossfade(true)
                        .size(150, 150)
                        .bitmapConfig(Bitmap.Config.RGB_565)
                        .build(),
                    loading = {
                        CircularProgressIndicator(
                            color = Color.LightGray,
                            modifier = Modifier.padding(48.dp)
                        )
                    },
                    contentDescription = stringResource(R.string.content_description_product_thumbnail),
                    contentScale = ContentScale.Fit,
                    modifier = modifier.fillMaxHeight()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                )
                {
                    IconButton(
                        onClick = onAddToCartClick,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            modifier = Modifier,
                            imageVector = Icons.Default.AddCircle,
                            contentDescription = stringResource(R.string.content_description_add_to_cart),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(
                        onClick = onFavoriteClick,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            modifier = Modifier,
                            imageVector = Icons.Default.Favorite,
                            contentDescription = stringResource(R.string.content_description_favorite_icon),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Column(modifier = modifier
                .padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    text = product.title.orEmpty(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = stringResource(R.string.price, product.price.toString()),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Preview
@Composable
fun FavoriteProductViewPreview() {
    EnUygunCaseTheme {
        FavoriteProductView(
            product = FavoritesEntity(
                id = 1,
                title = "Sample Product",
                price = 99.99,
                thumbnail = "https://via.placeholder.com/150",
                isFavorite = true
            ),
            onFavoriteClick = {},
            onAddToCartClick = {},
            onProductClick = {}
        )
    }
}