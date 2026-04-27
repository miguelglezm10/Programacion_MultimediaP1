package com.example.pm_sfp.interfaces

import android.provider.MediaStore
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

object Routes {
    const val HOME = "home"
    const val AUDIO = "audio"

}

@Composable
fun AppNav(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }

        composable(Routes.AUDIO) {
            AudioScreen()
        }
    }
}
