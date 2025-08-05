package com.onurbarman.enuyguncase.presentation.checkout

import com.onurbarman.enuyguncase.MainDispatcherRule
import com.onurbarman.enuyguncase.data.datasource.local.entity.OrdersEntity
import com.onurbarman.enuyguncase.domain.usecase.local.cart.ClearCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.cart.GetCartDbUseCase
import com.onurbarman.enuyguncase.domain.usecase.local.orders.InsertOrderDbUseCase
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class CheckoutViewModelTest {

    private lateinit var insertOrderDbUseCase: InsertOrderDbUseCase
    private lateinit var getCartDbUseCase: GetCartDbUseCase
    private lateinit var clearCartDbUseCase: ClearCartDbUseCase
    private lateinit var viewModel: CheckoutViewModel

    @get:Rule
    val dispatcherRule = MainDispatcherRule()

    @Before
    fun setup() {

        insertOrderDbUseCase = mockk(relaxed = true)
        getCartDbUseCase = mockk()
        clearCartDbUseCase = mockk(relaxed = true)

        viewModel = CheckoutViewModel(
            insertOrderDbUseCase,
            getCartDbUseCase,
            clearCartDbUseCase
        )
    }

    @Test
    fun `checkout triggers insertOrderDbUseCase and clearCartDbUseCase`() = runTest {
        val order = OrdersEntity(
            products = listOf("Product A x2"),
            totalPrice = 20.0
        )

        viewModel.updateName("Test")
        viewModel.updateEmail("test@test.com")
        viewModel.updatePhone("123456789")
        viewModel.apply {
            _uiStateCheckout.value = _uiStateCheckout.value.copy(order = order)
        }

        viewModel.checkout()

        advanceUntilIdle()

        coVerify { insertOrderDbUseCase(order) }
        coVerify { clearCartDbUseCase() }
    }

    @Test
    fun `updateName updates state correctly`() {
        viewModel.updateName("Onur")
        assertEquals("Onur", viewModel.uiStateCheckout.value.name)
    }

    @Test
    fun `updateEmail updates state correctly`() {
        viewModel.updateEmail("onur@test.com")
        assertEquals("onur@test.com", viewModel.uiStateCheckout.value.email)
    }

    @Test
    fun `updatePhone updates state correctly`() {
        viewModel.updatePhone("5551234567")
        assertEquals("5551234567", viewModel.uiStateCheckout.value.phone)
    }
}