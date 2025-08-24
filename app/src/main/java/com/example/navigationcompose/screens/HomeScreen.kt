package com.example.navigationcompose.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavHostController) {
    Box(modifier = modifier.clickable {
        navController.navigate(route = Screens.DetailScreen.passId(5))
    }, contentAlignment = Alignment.Center) {
        Text(
            text = "Home Screen",
            style = MaterialTheme.typography.displayLarge
        )
    }
}

@Composable
@Preview(showBackground = true)
fun HomeScreenPreview(modifier: Modifier = Modifier) {
    HomeScreen(modifier = modifier, navController = rememberNavController())
}