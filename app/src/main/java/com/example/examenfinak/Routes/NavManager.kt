package com.example.examenfinak.Routes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examenfinak.Network.JokeViewModel
import com.example.examenfinak.initial.InitialScreen
import com.example.examenfinak.list.ListScreen
@Composable
fun NavManager(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val viewmodel: JokeViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = InitialRoute,
        modifier = modifier
    ) {
        composable<InitialRoute> { InitialScreen(navController) }
        composable<ListRoute> { ListScreen(navController, viewmodel) }
    }
}
