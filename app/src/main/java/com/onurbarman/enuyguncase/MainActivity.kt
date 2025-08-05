package com.onurbarman.enuyguncase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.onurbarman.enuyguncase.ui.navigation.NavGraphs
import com.onurbarman.enuyguncase.ui.theme.EnUygunCaseTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private lateinit var navHostController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            EnUygunCaseTheme {
                navHostController = rememberNavController()

                NavGraphs(navController = navHostController)
            }
        }
    }
}