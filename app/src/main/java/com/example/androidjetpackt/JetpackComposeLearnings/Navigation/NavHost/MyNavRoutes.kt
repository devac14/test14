package com.example.androidjetpackt.JetpackComposeLearnings.Navigation.NavHost

import kotlinx.serialization.Serializable

@Serializable
sealed class MyNavRoutes {
    @Serializable
    object LoginScreen : MyNavRoutes()

    @Serializable
    object HomeScreenUI : MyNavRoutes()

    @Serializable
    data class WelcomeScreeenUI(val username: String) : MyNavRoutes()
}