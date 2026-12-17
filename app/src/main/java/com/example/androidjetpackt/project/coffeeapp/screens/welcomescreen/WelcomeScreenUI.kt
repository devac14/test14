package com.example.androidjetpackt.project.coffeeapp.screens.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidjetpackt.R

@Composable
fun WelcomeScreenUI() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.coffee_unsplash),
            contentDescription = "Background Image",
            modifier = Modifier.fillMaxSize(),
        )
        Text(
            "The is right",
            modifier = Modifier.align(Alignment.BottomCenter)
        )
        Text(
            "The is wrong",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenUIpreview() {
    WelcomeScreenUI()
}