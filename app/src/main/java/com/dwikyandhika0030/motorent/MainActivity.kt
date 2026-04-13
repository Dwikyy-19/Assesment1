package com.dwikyandhika0030.motorent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.dwikyandhika0030.motorent.navigation.NavGraph
import com.dwikyandhika0030.motorent.ui.theme.MotoRentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MotoRentTheme {
                val navController = rememberNavController()
                NavGraph(navController)
            }
        }
    }
}