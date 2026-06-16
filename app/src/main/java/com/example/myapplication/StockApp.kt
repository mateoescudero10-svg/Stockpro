package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun StockApp() {
    val navController = rememberNavController()
    val viewModel: StockViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLogin = { name ->
                navController.navigate("catalog/$name")
            })
        }
        composable(
            "catalog/{operarioName}",
            arguments = listOf(navArgument("operarioName") { type = NavType.StringType })
        ) { backStackEntry ->
            val operarioName = backStackEntry.arguments?.getString("operarioName") ?: ""
            CatalogScreen(
                operarioName = operarioName,
                viewModel = viewModel,
                onProductClick = { productId ->
                    navController.navigate("edit/$productId")
                },
                onViewReport = {
                    navController.navigate("report")
                }
            )
        }
        composable(
            "edit/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            EditStockScreen(
                productId = productId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable("report") {
            ReportScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
