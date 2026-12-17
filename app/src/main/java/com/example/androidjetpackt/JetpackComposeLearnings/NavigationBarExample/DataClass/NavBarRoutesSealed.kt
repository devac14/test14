package com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.DataClass

import kotlinx.serialization.Serializable

@Serializable
sealed class NavBarRoutes {
    @Serializable
    object HomeScreenNavUI : NavBarRoutes()

    @Serializable
    object ProfileScreenNavUI : NavBarRoutes()

    @Serializable
    object NotificationScreenNavUI : NavBarRoutes()

    @Serializable
    object SettingsScreenNavUI : NavBarRoutes()
}
