package com.example.androidjetpackt.JetpackComposeLearnings.RowColumnBoxLayout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun RowExample(){
    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly,modifier = Modifier
        .background(color = Color.Red)
        .fillMaxSize()
    ){
        Text("Shikha", fontSize = 40.sp, modifier = Modifier)
        Text("Patel",fontSize = 30.sp, modifier = Modifier)
        Text("Here",fontSize = 20.sp, modifier = Modifier)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun RowExamplePreview() {
    RowExample()
}
