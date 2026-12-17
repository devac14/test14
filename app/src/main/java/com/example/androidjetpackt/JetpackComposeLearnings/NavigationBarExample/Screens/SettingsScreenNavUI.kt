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
fun SettingsScreenNavUI(navController: NavHostController) {
    Scaffold(bottomBar = { MyNavigationBarExample(navController, "Settings") }) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .background(color = Color.Blue),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Profile Screen", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SettingsScreenNavUIPreview() {
    val navController = rememberNavController()
    SettingsScreenNavUI(navController)
}