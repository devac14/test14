package com.example.androidjetpackt.JetpackComposeLearnings.Dividers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DividersExample(){

    Column(modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Text")
        HorizontalDivider(modifier = Modifier, thickness = 5.dp, color = Color.Magenta)
        Text("Text")
        VerticalDivider()
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DividersExamplePreview(){
    DividersExample()
}