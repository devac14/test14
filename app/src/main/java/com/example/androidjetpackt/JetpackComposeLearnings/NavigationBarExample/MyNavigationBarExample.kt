package com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.DataClass.NavBarRoutes
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.DataClass.NavItem

@Composable
fun MyNavigationBarExample(navController: NavHostController, key: String) {
    val navItems = listOf(
        NavItem("Home", Icons.Default.Home, NavBarRoutes.HomeScreenNavUI),
        NavItem("Profile", Icons.Default.AccountCircle, NavBarRoutes.ProfileScreenNavUI),
        NavItem("Notification", Icons.Default.Notifications, NavBarRoutes.NotificationScreenNavUI),
        NavItem("Settings", Icons.Default.Settings, NavBarRoutes.SettingsScreenNavUI)
    )

    NavigationBar() {
        navItems.forEach {
            NavigationBarItem(
                onClick = {
                    navController.navigate(it.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                selected = it.name == key,
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Red,
                    selectedTextColor = Color.Red,
                    indicatorColor = Color.White,
                    unselectedIconColor = Color.Black,
                    unselectedTextColor = Color.Black
                ),
                icon = {
                    Icon(
                        imageVector = it.icon,
                        contentDescription = it.name
                    )
                },
                label = { Text(it.name) })
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun MyNavigationBarPreviewExample() {
    val navController = rememberNavController()
    MyNavigationBarExample(navController, "")
}