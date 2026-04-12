package com.example.wineshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                WineApp()
            }
        }
    }
}

sealed class Route(val path: String) {
    data object Home : Route("home")
    data object Cart : Route("cart")
    data object Details : Route("details/{wineId}") {
        fun create(wineId: String) = "details/$wineId"
    }
}

@Composable
fun WineApp() {
    val nav = rememberNavController()
    val cartVm: CartViewModel = viewModel()
    val wines = sampleWines()

    // For badge updates
    val items by cartVm.items.collectAsState()
    val cartCount = items.sumOf { it.qty }

    NavHost(navController = nav, startDestination = Route.Home.path) {
        composable(Route.Home.path) {
            HomeScreen(
                wines = wines,
                cartCount = cartCount,
                onWineClick = { wine -> nav.navigate(Route.Details.create(wine.id)) },
                onCartClick = { nav.navigate(Route.Cart.path) }
            )
        }

        composable(
            route = Route.Details.path,
            arguments = listOf(navArgument("wineId") { type = NavType.StringType })
        ) { backStackEntry ->
            val wineId = backStackEntry.arguments?.getString("wineId") ?: return@composable
            val wine = wines.first { it.id == wineId }

            DetailsScreen(
                wine = wine,
                onBack = { nav.popBackStack() },
                onAddToCart = { cartVm.addToCart(wine) },
                onGoToCart = { nav.navigate(Route.Cart.path) }
            )
        }

        composable(Route.Cart.path) {
            CartScreen(
                cartVm = cartVm,
                onBack = { nav.popBackStack() }
            )
        }
    }
}