package com.example.navigationcompose.screens

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

private const val TAG = "NavGraph"


@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    startDestination: String = Screens.HomeScreen.route,
    navController: NavHostController
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(route = Screens.HomeScreen.route) {
            HomeScreen(modifier = modifier, navController)
        }
        composable(
            route = Screens.DetailScreen.route,
            arguments = listOf(navArgument(name = DETAIL_ARGUMENT_KEY) {
                type = NavType.IntType
            })
        ) {
            Log.d(TAG, "NavGraph: id is ${it.arguments?.getInt(DETAIL_ARGUMENT_KEY).toString()}")
            DetailScreen(modifier = modifier, navController)
        }
    }
}