package com.onurbarman.enuyguncase.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.toRoute
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.presentation.cart.CartScreen
import com.onurbarman.enuyguncase.presentation.checkout.CheckoutScreen
import com.onurbarman.enuyguncase.presentation.detail.DetailScreen
import com.onurbarman.enuyguncase.presentation.favorites.FavoritesScreen
import com.onurbarman.enuyguncase.presentation.home.HomeScreen
import com.onurbarman.enuyguncase.presentation.orders.OrdersScreen
import com.onurbarman.enuyguncase.ui.navigation.bottombar.BottomBarNavigation
import com.onurbarman.enuyguncase.ui.navigation.bottombar.BottomBarNavigationItem
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraphs(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    var selectedBottomBarIndex by remember { mutableIntStateOf(0) }
    val currentRoute = navBackStackEntry?.destination?.route?.substringAfterLast(".")
    val destinationHasBottomBar = currentRoute in BottomBarNavigationItem.entries.map { it.route.toString() }

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text(
                        text = navigationTitle(currentRoute),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    if (!destinationHasBottomBar) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (destinationHasBottomBar) {
                BottomBarNavigation(
                    modifier = Modifier
                        .fillMaxWidth()
                        ,
                    selectedItemIndex = selectedBottomBarIndex,
                    onNavigationItemClick = { destination, index ->
                        selectedBottomBarIndex = index

                        navController.navigate(destination) {
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    ) { contentPadding ->
        NavHost(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            navController = navController,
            startDestination = AppDestination.Home
        ) {
            composable<AppDestination.Home> {
                HomeScreen(navController = navController)
            }
            composable<AppDestination.Detail> { backStackEntry ->
                val productId = backStackEntry.toRoute<AppDestination.Detail>().id
                DetailScreen(id = productId)
            }
            composable<AppDestination.Cart> {
                CartScreen(navController = navController)
            }
            composable<AppDestination.Checkout> {
                CheckoutScreen(navController = navController)
            }
            composable<AppDestination.Favorites> {
                FavoritesScreen(navController = navController)
            }
            composable<AppDestination.Orders> {
                OrdersScreen()
            }
        }
    }
}

@Composable
fun navigationTitle(currentRoute: String?): String {
    val route = currentRoute?.substringBeforeLast("/")
    return when (route) {
        AppDestination.Home.toString() -> stringResource(id = R.string.top_bar_home_title)
        AppDestination.Cart.toString() -> stringResource(id = R.string.top_bar_cart_title)
        AppDestination.Checkout.toString() -> stringResource(id = R.string.top_bar_checkout_title)
        AppDestination.Favorites.toString() -> stringResource(id = R.string.top_bar_favorites_title)
        AppDestination.Orders.toString() -> stringResource(id = R.string.top_bar_orders_title)
        stringResource(id = R.string.navigation_route_detail) -> stringResource(id = R.string.top_bar_detail_title)
        else -> {
            stringResource(R.string.app_name)
        }
    }
}