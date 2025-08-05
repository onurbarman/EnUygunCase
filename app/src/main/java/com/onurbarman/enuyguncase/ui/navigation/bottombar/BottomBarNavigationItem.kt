package com.onurbarman.enuyguncase.ui.navigation.bottombar

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination

enum class BottomBarNavigationItem(
    val route: AppDestination,
    val icon: ImageVector,
    @StringRes val titleResId: Int
) {
    HOME(
        route = AppDestination.Home,
        icon = Icons.Default.Home,
        titleResId = R.string.bottom_navigation_home
    ),
    FAVORITES(
        route = AppDestination.Favorites,
        icon = Icons.Default.Favorite,
        titleResId = R.string.bottom_navigation_favorites
    ),
    CART(
        route = AppDestination.Cart,
        icon = Icons.Default.ShoppingCart,
        titleResId = R.string.bottom_navigation_cart
    ),
    ORDERS(
        route = AppDestination.Orders,
        icon = Icons.Default.AccountCircle,
        titleResId = R.string.bottom_navigation_orders
    )
}