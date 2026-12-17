package com.example.androidjetpackt.JetpackComposeLearnings.PracTest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun NormalVerticalScrollExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Hello")
        Text(text = "World")
        Text(text = "Welcome")
        Text(text = "To")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
        Text(text = "Jetpack Compose")
        Text(text = "Tutorial")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PractExamplePreview() {
    NormalVerticalScrollExample()
}