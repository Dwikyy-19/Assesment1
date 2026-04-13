package com.dwikyandhika0030.motorent.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.dwikyandhika0030.motorent.ui.screen.HomeScreen
import com.dwikyandhika0030.motorent.ui.screen.ResultScreen
import com.dwikyandhika0030.motorent.ui.screen.AboutScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {


        composable("home") {
            HomeScreen(navController)
        }


        composable("result/{nama}/{motor}/{hari}/{total}") {

            val nama = it.arguments?.getString("nama") ?: ""
            val motor = it.arguments?.getString("motor") ?: ""
            val hari = it.arguments?.getString("hari") ?: ""
            val total = it.arguments?.getString("total") ?: ""

            ResultScreen(navController, nama, motor, hari, total)
        }


        composable("about") {
            AboutScreen(navController)
        }
    }
}