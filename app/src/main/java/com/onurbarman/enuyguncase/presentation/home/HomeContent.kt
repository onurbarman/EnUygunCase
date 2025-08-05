package com.onurbarman.enuyguncase.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.data.model.Product
import com.onurbarman.enuyguncase.presentation.home.view.ProductView
import com.onurbarman.enuyguncase.presentation.home.view.SearchFilterView
import com.onurbarman.enuyguncase.presentation.home.view.SearchView
import com.onurbarman.enuyguncase.ui.theme.EnUygunCaseTheme

@Composable
fun HomeContent(
    state: HomeState,
    onProductClick: (Int) -> Unit,
    selectedFilterCategoryText: String,
    selectedSortingOptionText: String,
    onSelectFilter: (String) -> Unit,
    onSelectSort: (String) -> Unit,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var filterCategoriesExpanded by remember { mutableStateOf(false) }
    var sortingOptionsExpanded by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = modifier
            .clickable {
                focusManager.clearFocus()
            }
            .padding(horizontal = 16.dp)
            .padding(top = 16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        )
        {
            SearchView(
                query = state.query,
                onQueryChange = onQueryChange,
                modifier = Modifier.weight(1f)
            )

            Column(
                modifier = Modifier.wrapContentSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                SearchFilterView(
                    title = stringResource(R.string.title_filter),
                    iconResId = R.drawable.ic_filter,
                    onClick = {
                        filterCategoriesExpanded = !filterCategoriesExpanded
                    },
                    modifier = Modifier.wrapContentSize(),
                    isSelected = state.filter != null
                )

                SearchFilterView(
                    title = stringResource(R.string.title_sort),
                    iconResId = R.drawable.ic_sort,
                    onClick = {
                        sortingOptionsExpanded = !sortingOptionsExpanded
                    },
                    modifier = Modifier.wrapContentSize(),
                    isSelected = state.sort != null
                )
            }

        }

        Spacer(Modifier.height(16.dp))

        state.products?.let { products ->
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(
                    count = products.size,
                    key = { index -> products[index].id ?: -1 }
                ) { index ->
                    val product = products[index]

                    ProductView(
                        modifier = Modifier,
                        product = product,
                        onProductClick = onProductClick
                    )
                }
            }
        }

        if (filterCategoriesExpanded) {
            DropDownMenuView(
                options = state.categories,
                selectedOption = selectedFilterCategoryText,
                expanded = true,
                onDismissRequest = { filterCategoriesExpanded = false },
                onSelectOption = onSelectFilter
            )
        }

        if (sortingOptionsExpanded) {
            DropDownMenuView(
                options = stringArrayResource(R.array.sorting_options).toList(),
                selectedOption = selectedSortingOptionText,
                expanded = true,
                onDismissRequest = { sortingOptionsExpanded = false },
                onSelectOption = onSelectSort
            )
        }
    }
}

@Composable
private fun DropDownMenuView(
    options: List<String>,
    selectedOption: String,
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    onSelectOption: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier.wrapContentSize()
    ) {
        options.forEach { selectionOption ->
            DropdownMenuItem(
                text = {
                    Row(
                        modifier = Modifier.wrapContentSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (selectionOption == selectedOption) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(selectionOption)
                    }

                },
                onClick = {
                    onSelectOption(selectionOption)
                    onDismissRequest()
                }
            )
        }
    }
}

@Preview
@Composable
private fun HomeViewPreview() {
    EnUygunCaseTheme {
        HomeContent(
            state = HomeState(
                isLoading = false,
                products = listOf(
                    Product(
                        id = 1,
                        title = "Product Title",
                        description = "Product Description",
                        price = 100000.0,
                        thumbnail = "https://www.google.com/images/branding/googlelogo/2x/googlelogo_color_272x92dp.png"
                    )
                )
            ),
            onQueryChange = {},
            onProductClick = {},
            selectedFilterCategoryText = "All",
            selectedSortingOptionText = "Default",
            onSelectFilter = {},
            onSelectSort = {}
        )
    }
}