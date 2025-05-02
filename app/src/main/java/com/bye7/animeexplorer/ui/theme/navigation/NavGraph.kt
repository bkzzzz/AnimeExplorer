package com.bye7.animeexplorer.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.bye7.animeexplorer.ui.theme.screens.*

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = "landing") {
        composable("landing") {
            HomeLandingScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("list") {
            ApiAListScreen(navController)
        }
        composable(
            route = "detail/{id}?fromFile={fromFile}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("fromFile") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) { back ->
            val id = back.arguments!!.getInt("id")
            val fromFile = back.arguments!!.getBoolean("fromFile")
            ApiBDetailScreen(navController, id, fromFile)
        }
        composable("settings") {
            SettingsScreen(navController)
        }
        composable("info") {
            InfoScreen(navController)
        }
    }
}
