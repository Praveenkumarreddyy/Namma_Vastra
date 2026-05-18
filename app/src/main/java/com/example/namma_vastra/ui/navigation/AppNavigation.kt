package com.example.namma_vastra.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.namma_vastra.ui.components.BottomNavigationBar
import com.example.namma_vastra.ui.screens.LoomGalleryScreen
import com.example.namma_vastra.ui.screens.MaterialCostingScreen
import com.example.namma_vastra.ui.screens.TrendBoardScreen
import com.example.namma_vastra.ui.screens.WeaversStoryScreen

sealed class Screen(val route: String, val title: String) {
    object TrendBoard : Screen("trends", "Trends")
    object LoomGallery : Screen("gallery", "Gallery")
    object MaterialCosting : Screen("price", "Pricing")
    object WeaversStory : Screen("story", "History")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.TrendBoard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.TrendBoard.route) {
                TrendBoardScreen()
            }
            composable(Screen.LoomGallery.route) {
                LoomGalleryScreen()
            }
            composable(Screen.MaterialCosting.route) {
                MaterialCostingScreen()
            }
            composable(Screen.WeaversStory.route) {
                WeaversStoryScreen()
            }
        }
    }
}
