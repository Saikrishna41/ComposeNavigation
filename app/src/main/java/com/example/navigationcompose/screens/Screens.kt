package com.example.navigationcompose.screens

const val DETAIL_ARGUMENT_KEY = "id"

sealed class Screens(val route: String) {
    data object HomeScreen : Screens("home_screen")
    data object DetailScreen : Screens("detail_screen/{$DETAIL_ARGUMENT_KEY}") {
        fun passId(id: Int): String {
            return this.route.replace(oldValue = "{$DETAIL_ARGUMENT_KEY}", newValue = id.toString())
        }
    }
}