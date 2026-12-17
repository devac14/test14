package com.example.androidjetpackt.JetpackComposeLearnings.Modifiers

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ModifierExample() {
    Column(
        modifier = Modifier
            .padding(20.dp)
            .background(color = Color.Gray, shape = RoundedCornerShape(10.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .height(50.dp)
                .padding(10.dp)
                .fillMaxWidth()
                .background(color = Color.Cyan, shape = RoundedCornerShape(20.dp)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("Shikha", modifier = Modifier.background(color = Color.Red))
            Text("Patel")
            Text("Here")
        }
        Box(
            modifier = Modifier
                .background(color = Color.Green, shape = RoundedCornerShape(20.dp))
                .size(200.dp)
                .clickable(onClick = {})
                .border(width = 2.dp, color = Color.Blue, shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text("Center", color = Color.Magenta)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(10.dp)
                .background(color = Color.Cyan, shape = RoundedCornerShape(20.dp)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("ABC")
            Text("DEF")
            Text("GHI")
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun ModifierExamplePreview() {
    ModifierExample()
}