package com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.DataClass

import androidx.compose.ui.graphics.vector.ImageVector

data class NavItem(
    val name: String,
    val icon: ImageVector,
    val route : NavBarRoutes
)