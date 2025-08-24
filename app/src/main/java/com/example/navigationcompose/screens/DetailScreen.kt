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
fun DetailScreen(modifier: Modifier = Modifier, navController: NavHostController) {
    Box(modifier = modifier.clickable {
        navController.navigate(Screens.HomeScreen.route) {
            popUpTo(Screens.HomeScreen.route) {
                inclusive = true
            }
        }
    }, contentAlignment = Alignment.Center) {
        Text(
            text = "Detail Screen",
            style = MaterialTheme.typography.displayLarge
        )
    }
}

@Composable
@Preview(showBackground = true)
fun DetailScreenPreview(modifier: Modifier = Modifier) {
    DetailScreen(modifier = modifier, navController = rememberNavController())
}