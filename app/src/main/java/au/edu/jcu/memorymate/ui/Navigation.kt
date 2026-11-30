package au.edu.jcu.memorymate.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MemoryMateNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "landing") {
        composable("landing") {
            LandingScreen(
                onStartLearning = { navController.navigate("activity") },
                onViewStats = { navController.navigate("statistics") },
                onOpenSettings = { navController.navigate("settings") }
            )
        }
        composable("activity") {
            ActivityScreen(onBack = { navController.popBackStack() })
        }
        composable("statistics") {
            StatisticsScreen(onBack = { navController.popBackStack() })
        }
        composable("settings") {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}