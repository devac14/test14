package com.example.androidjetpackt.JetpackComposeLearnings.Buttons

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AllButtonExample() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { Toast.makeText(context, "Button Clicked", Toast.LENGTH_SHORT).show() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(5.dp),
            border = BorderStroke(2.dp, color = Color.Magenta),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 30.dp,
                pressedElevation = 20.dp
            )
        ) {
            Row(modifier = Modifier.padding(5.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Button")
                Icon(
                    imageVector = Icons.Default.ArrowRight,
                    contentDescription = "Arrow",
                    tint = Color.White
                )

            }
        }

        OutlinedButton(onClick = {}){
            Text("Outlined Button")
        }
        TextButton(onClick = {}){
            Text("Text Button")
        }
        IconButton(onClick = {}){
            Icon(imageVector = Icons.Default.ArrowRight, contentDescription = "Arrow")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AllButtonExamplePreview() {
    AllButtonExample()
}