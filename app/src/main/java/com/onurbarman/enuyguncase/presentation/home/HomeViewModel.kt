package com.onurbarman.enuyguncase.presentation.home

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onurbarman.enuyguncase.data.model.Categories
import com.onurbarman.enuyguncase.data.model.ProductResponse
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.remote.GetCategoriesUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.GetProductsByFilterAndSortUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.GetProductsByFilterUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.GetProductsBySortUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.GetProductsUseCase
import com.onurbarman.enuyguncase.domain.usecase.remote.SearchProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getProductsByFilterUseCase: GetProductsByFilterUseCase,
    private val getProductsBySortUseCase: GetProductsBySortUseCase,
    private val getProductsByFilterAndSortUseCase: GetProductsByFilterAndSortUseCase,
    private val searchProductUseCase: SearchProductUseCase
): ViewModel() {

    private val _uiStateProduct = MutableStateFlow(HomeState())
    val uiStateProduct: StateFlow<HomeState> = _uiStateProduct

    private val _query = mutableStateOf("")
    val query: State<String> get() = _query

    fun getProducts() {
        viewModelScope.launch {
            getProductsUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductsResult)
        }
    }

    fun getCategories() {
        viewModelScope.launch {
            getCategoriesUseCase()
                .flowOn(Dispatchers.IO)
                .collect(::onGetCategoriesResult)
        }
    }

    fun getProductsByFilter(category: String) {
        if (category == "All") {
            _uiStateProduct.value = _uiStateProduct.value.copy(filter = null)
            getProducts()
            return
        }

        _uiStateProduct.value = _uiStateProduct.value.copy(filter = category)
        viewModelScope.launch {
            getProductsByFilterUseCase(category)
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductsResult)
        }
    }

    fun getProductsBySort(sortingOption: Pair<String, String>?) {
        if (sortingOption == null) {
            _uiStateProduct.value = _uiStateProduct.value.copy(sort = null)
            getProducts()
            return
        }

        _uiStateProduct.value = _uiStateProduct.value.copy(sort = sortingOption)
        viewModelScope.launch {
            getProductsBySortUseCase(sortingOption.first, sortingOption.second)
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductsResult)
        }
    }

    fun getProductsByFilterAndSort(category: String, sortingOption: Pair<String, String>?) {
        if (category == "All") {
            _uiStateProduct.value = _uiStateProduct.value.copy(filter = null)
            getProductsBySort(sortingOption)
            return
        }

        if (sortingOption == null) {
            _uiStateProduct.value = _uiStateProduct.value.copy(sort = null)
            getProductsByFilter(category)
            return
        }

        _uiStateProduct.value = _uiStateProduct.value.copy(filter = category)
        _uiStateProduct.value = _uiStateProduct.value.copy(sort = sortingOption)

        viewModelScope.launch {
            getProductsByFilterAndSortUseCase(
                category = category,
                sortBy = sortingOption.first,
                order = sortingOption.second
            )
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductsResult)
        }
    }

    @OptIn(FlowPreview::class)
    fun searchProduct(query: String) {
        _query.value = query
        _uiStateProduct.value = _uiStateProduct.value.copy(query = query)

        viewModelScope.launch {
            searchProductUseCase(_query.value)
                .debounce(300)
                .flowOn(Dispatchers.IO)
                .collect(::onGetProductsResult)
        }
    }

    private fun onGetProductsResult(result: NetworkResult<ProductResponse>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(
                    isLoading = false,
                    products = result.data.products
                )
            }
        }
    }

    private fun onGetCategoriesResult(result: NetworkResult<Categories>) {
        when(result) {
            is NetworkResult.Loading -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = true)
            }

            is NetworkResult.Error -> {
                _uiStateProduct.value = _uiStateProduct.value.copy(isLoading = false)
            }

            is NetworkResult.Success -> {
                val categories: List<String> = listOf("All") + result.data

                _uiStateProduct.value = _uiStateProduct.value.copy(
                    isLoading = false,
                    categories = categories
                )
            }
        }
    }
}