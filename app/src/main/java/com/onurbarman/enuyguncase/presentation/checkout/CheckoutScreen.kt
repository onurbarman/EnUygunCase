package com.onurbarman.enuyguncase.presentation.checkout

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.onurbarman.enuyguncase.R
import com.onurbarman.enuyguncase.core.util.Extensions.showToast
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination

@Composable
fun CheckoutScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    val state by viewModel.uiStateCheckout.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.getCart()
    }

    CheckoutContent(
        modifier = modifier,
        state = state,
        onPayClick = {
            viewModel.checkout()
            context.showToast(context.getString(R.string.toast_order_placed))
            navController.navigate(AppDestination.Orders)
        },
        onNameChange = {
            viewModel.updateName(it)
        },
        onEmailChange = {
            viewModel.updateEmail(it)
        },
        onPhoneChange = {
            viewModel.updatePhone(it)
        }
    )
}