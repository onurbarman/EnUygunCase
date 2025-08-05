package com.onurbarman.enuyguncase.ui.navigation.destination

import kotlinx.serialization.Serializable

sealed class AppDestination {
    @Serializable
    data object Home: AppDestination()

    @Serializable
    data class Detail(val id: Int): AppDestination()

    @Serializable
    data object Cart: AppDestination()

    @Serializable
    data object Checkout: AppDestination()

    @Serializable
    data object Favorites: AppDestination()

    @Serializable
    data object Orders: AppDestination()
}