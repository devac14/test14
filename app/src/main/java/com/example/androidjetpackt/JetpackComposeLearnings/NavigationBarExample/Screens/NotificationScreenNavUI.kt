package com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.Screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.androidjetpackt.JetpackComposeLearnings.NavigationBarExample.MyNavigationBarExample

@Composable
fun NotificationScreenNavUI(navController: NavHostController) {
    Scaffold(bottomBar = { MyNavigationBarExample(navController, "Notification") }) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
            .background(color = Color.Magenta),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Notification Screen", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NotificationScreenNavUIPreview() {
    val navController = rememberNavController()
    NotificationScreenNavUI(navController)
}