package com.dwikyandhika0030.motorent

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        // SCREEN 1
        composable("home") {
            HomeScreen(navController)
        }

        // SCREEN 2
        composable("result/{nama}/{motor}/{hari}/{total}") {

            val nama = it.arguments?.getString("nama") ?: ""
            val motor = it.arguments?.getString("motor") ?: ""
            val hari = it.arguments?.getString("hari") ?: ""
            val total = it.arguments?.getString("total") ?: ""

            ResultScreen(nama, motor, hari, total)
        }
    }
}