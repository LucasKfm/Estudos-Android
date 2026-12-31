package com.app4funbr.estudosandroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app4funbr.estudosandroid.computedstate.ComputedStateOfScreen
import com.app4funbr.estudosandroid.home.data.InMemoryExampleRepository.Companion.EXAMPLE_COMPUTED_STATE_OF
import com.app4funbr.estudosandroid.home.presentation.HomeScreen

private const val ROUTE_HOME = "home"

/**
 * Grafo de navegação do app: a Home e uma rota por exemplo.
 *
 * Ao criar um novo exemplo, adicione aqui um `composable(<id do exemplo>)`.
 */
@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ROUTE_HOME) {
        composable(ROUTE_HOME) {
            HomeScreen(onExampleClick = { navController.navigate(it.id) })
        }
        composable(EXAMPLE_COMPUTED_STATE_OF) {
            ComputedStateOfScreen(onBack = { navController.popBackStack() })
        }
    }
}
