package com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.DataClass.NavBarRoutes
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Screens.HomeScreenNavUI
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Screens.NotificationScreenNavUI
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Screens.ProfileScreenNavUI
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Screens.SettingsScreenNavUI

@Composable
fun NavBarNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = NavBarRoutes.HomeScreenNavUI) {
        composable<NavBarRoutes.HomeScreenNavUI> {
            HomeScreenNavUI(navController)
        }
        composable<NavBarRoutes.ProfileScreenNavUI> {
            ProfileScreenNavUI(navController)
        }
        composable<NavBarRoutes.NotificationScreenNavUI> {
            NotificationScreenNavUI(navController)
        }
        composable<NavBarRoutes.SettingsScreenNavUI> {
            SettingsScreenNavUI(navController)
        }
    }
}
