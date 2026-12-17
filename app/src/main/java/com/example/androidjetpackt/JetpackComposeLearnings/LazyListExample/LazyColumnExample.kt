package com.example.androidjetpackt.JetpackComposeLearnings.LazyListExample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LazyColumnExample() {

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(vertical = 80.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(100) {
            Text(
                text = "Item ${it+1}",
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
private fun LazyColumnExamplePreview() {
    LazyColumnExample()
}