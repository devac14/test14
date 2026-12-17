package com.example.androidjetpackt.JetpackComposeLearnings.Navigation.NavGarph

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.androidjetpackt.JetpackComposeLearnings.Navigation.NavHost.MyNavRoutes
import com.example.androidjetpackt.JetpackComposeLearnings.Navigation.Screens.HomeScreen
import com.example.androidjetpackt.JetpackComposeLearnings.Navigation.Screens.LoginScreen
import com.example.androidjetpackt.JetpackComposeLearnings.Navigation.Screens.WelcomeScreenUI

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MyNavRoutes.LoginScreen) {
        composable<MyNavRoutes.LoginScreen> {
            LoginScreen(navController)
        }
        composable<MyNavRoutes.HomeScreenUI> {
            HomeScreen(navController)
        }
        composable<MyNavRoutes.WelcomeScreeenUI> { backStackEntry ->
            val data = backStackEntry.toRoute<MyNavRoutes.WelcomeScreeenUI>()
            WelcomeScreenUI(username = data.username, navController)
        }
    }
}