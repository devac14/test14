package com.example.androidjetpackt.JetpackComposeLearnings.ScaffoldExample

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FABExample() {
    FloatingActionButton(onClick = { /*TODO*/ }, containerColor = Color.Black) {
        IconButton(
            onClick = {},
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White)
        }

    }
}