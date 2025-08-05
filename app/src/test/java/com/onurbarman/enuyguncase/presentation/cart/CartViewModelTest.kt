package com.onurbarman.enuyguncase.presentation.cart

import com.onurbarman.enuyguncase.MainDispatcherRule
import com.onurbarman.enuyguncase.data.datasource.local.entity.CartEntity
import com.onurbarman.enuyguncase.data.network.NetworkResult
import com.onurbarman.enuyguncase.domain.usecase.local.cart.DeleteCartProductDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.GetCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.InsertCartProductDbUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    private val getCartDbUseCase: GetCartDbUseCase = mockk()
    private val insertCartProductDbUseCase: InsertCartProductDbUseCase = mockk(relaxed = true)
    private val deleteCartProductDbUseCase: DeleteCartProductDbUseCase = mockk(relaxed = true)

    private lateinit var viewModel: CartViewModel

    private val fakeProduct = CartEntity(
        id = 1,
        title = "Test Product",
        price = 10.0,
        count = 1
    )

    @Before
    fun setup() {
        viewModel = CartViewModel(
            getCartDbUseCase,
            insertCartProductDbUseCase,
            deleteCartProductDbUseCase
        )
    }

    @Test
    fun `getCart emits Loading and Success updates state`() = runTest {
        val mockList = mutableListOf(fakeProduct)
        val flow = flowOf(
            NetworkResult.Loading,
            NetworkResult.Success(mockList)
        )
        coEvery { getCartDbUseCase() } returns flow

        viewModel.getCart()

        advanceUntilIdle() // Wait for coroutine

        val state = viewModel.uiStateCart.value
        assertEquals(false, state.isLoading)
        assertEquals(mockList, state.cart)
        assertEquals(10.0, state.totalPrice, 0.01)
    }

    @Test
    fun `increaseCartProductCount calls insert with incremented count`() = runTest {
        // Mock cart state to contain product
        val cartWithProduct = mutableListOf(fakeProduct)
        viewModel = CartViewModel(
            getCartDbUseCase,
            insertCartProductDbUseCase,
            deleteCartProductDbUseCase
        )
        viewModel.getCart() // To set initial state

        // Simulate current cart in UI state
        viewModel._uiStateCart.value = CartState(cart = cartWithProduct)

        coEvery { insertCartProductDbUseCase(any()) } returns 1
        coEvery { getCartDbUseCase() } returns flowOf(NetworkResult.Success(cartWithProduct))

        viewModel.increaseCartProductCount(fakeProduct)

        advanceUntilIdle()

        coVerify {
            insertCartProductDbUseCase(
                match {
                    it.id == fakeProduct.id && it.count == 2
                }
            )
        }
    }

    @Test
    fun `decreaseCartProductCount does not call insert if count is 1`() = runTest {
        val cartWithProduct = mutableListOf(fakeProduct)
        viewModel._uiStateCart.value = CartState(cart = cartWithProduct)

        viewModel.decreaseCartProductCount(fakeProduct)

        coVerify(exactly = 0) {
            insertCartProductDbUseCase(any())
        }
    }

    @Test
    fun `decreaseCartProductCount calls insert with decremented count`() = runTest {
        val productWithCount2 = fakeProduct.copy(count = 2)
        viewModel._uiStateCart.value = CartState(cart = mutableListOf(productWithCount2))

        coEvery { insertCartProductDbUseCase(any()) } returns 1
        coEvery { getCartDbUseCase() } returns flowOf(NetworkResult.Success(mutableListOf(productWithCount2)))

        viewModel.decreaseCartProductCount(productWithCount2)

        advanceUntilIdle()

        coVerify {
            insertCartProductDbUseCase(
                match { it.count == 1 }
            )
        }
    }

    @Test
    fun `deleteCartProduct calls delete and then getCart`() = runTest {
        val flow = flowOf(NetworkResult.Success(mutableListOf<CartEntity>()))
        coEvery { deleteCartProductDbUseCase(any()) } returns 1
        coEvery { getCartDbUseCase() } returns flow

        viewModel.deleteCartProduct(fakeProduct)

        advanceUntilIdle()

        coVerify { deleteCartProductDbUseCase(fakeProduct) }
        coVerify { getCartDbUseCase() }
    }
}