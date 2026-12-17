package com.example.androidjetpackt.JetpackComposeLearnings.LazyListExample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LazyRowExample() {
    LazyRow(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(100) {
            Text(
                text = "Item ${it + 1}",
                color = Color.White,
                modifier = Modifier
                    .background(color = Color.DarkGray)
                    .padding(60.dp)
            )
        }
    }

}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun LazyRowExamplePreview() {
    LazyRowExample()
}