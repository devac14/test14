package com.example.androidjetpackt.JetpackComposeLearnings.StateManagementAndHoisting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StateManagementExample() {
//    var score by remember { mutableStateOf(0) }  //lost value during screen rotation, and theme change
    var score by rememberSaveable { mutableStateOf(0) } //keep value during screen rotation, and theme change
    // survives configuration changes

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Score = $score",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { score++ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Increment +")
            }
            Spacer(modifier = Modifier.width(20.dp))
            Button(
                onClick = { score-- },
                modifier = Modifier.weight(1f),
                enabled = (score > 0)
            ) {
                Text("Decrement -")
            }
        }

    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun StateManagementAndStateHoistingExamplePreview() {
    StateManagementExample()
}

@Composable
fun StateHoistingExampleParent() {
    var score by rememberSaveable { mutableStateOf(0) }
    StateHoistingExampleChild(score, increment = { score++ }, decrement = { score-- })
}


//State hoisting means keeping the state in one common place and giving it to the Compose components that need it.
//In a real project, this lets many screens/components use and update the same value without creating separate copies.

// For example: An item added to the cart from the Product screen is reflected on
// the Home, Cart, and other screens, and any screen can update the same cart value and will be reflected to all of them.
@Composable
fun StateHoistingExampleChild(score: Int, increment: () -> Unit, decrement: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Score = $score",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { increment() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Increment +")
            }
            Spacer(modifier = Modifier.width(20.dp))
            Button(
                onClick = { decrement() },
                modifier = Modifier.weight(1f),
                enabled = (score > 0)
            ) {
                Text("Decrement -")
            }
        }
    }
}


@Preview
@Composable
private fun StateHoistingExamplePreview() {
    StateHoistingExampleParent()
}