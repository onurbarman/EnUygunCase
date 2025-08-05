package com.onurbarman.enuyguncase.presentation.home

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination

@Composable
fun HomeScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiStateProduct.collectAsStateWithLifecycle()
    val context = LocalContext.current

    var selectedFilterCategoryText by remember { mutableStateOf(context.getString(R.string.default_filter_value)) }
    var selectedSortingOptionText by remember { mutableStateOf(context.getString(R.string.default_sorting_option_value)) }

    LaunchedEffect(Unit) {
        viewModel.getProducts()
    }

    LaunchedEffect(Unit) {
        viewModel.getCategories()
    }

    when {
        state.isLoading -> {
            CircularProgressIndicator(modifier = modifier)
        }

        else -> {
            HomeContent(
                modifier = modifier,
                state = state,
                onProductClick = { productId ->
                    navController.navigate(AppDestination.Detail(id = productId))
                },
                selectedFilterCategoryText = selectedFilterCategoryText,
                selectedSortingOptionText = selectedSortingOptionText,
                onSelectFilter = { category ->
                    selectedFilterCategoryText = category

                    state.sort?.run {
                        viewModel.getProductsByFilterAndSort(category, this)
                    } ?: run {
                        viewModel.getProductsByFilter(category)
                    }
                },
                onSelectSort = { sortingOption ->
                    selectedSortingOptionText = sortingOption
                    val sortingOptionPair = getSortingOptions(sortingOption)

                    state.filter?.run {
                        viewModel.getProductsByFilterAndSort(this, sortingOptionPair)
                    } ?: run {
                        viewModel.getProductsBySort(sortingOptionPair)
                    }

                },
                onQueryChange = { query ->
                    viewModel.searchProduct(query)
                }
            )
        }
    }
}

private fun getSortingOptions(sortingOption: String): Pair<String, String>? {
    return when(sortingOption) {
        "Title: Ascending" -> Pair("title", "asc")
        "Title: Descending" -> Pair("title", "desc")
        "Price: Low to High" -> Pair("price", "asc")
        "Price: High to Low" -> Pair("price", "desc")
        else -> { null }
    }
}