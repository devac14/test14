package com.example.androidjetpackt.JetpackComposeLearnings.Text

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun TextFieldExample(modifier: Modifier) {

    var textfieldinput by remember { mutableStateOf("") }

    TextField(
        value = textfieldinput,
        label = { Text("Enter Your Email") },
//        placeholder = { Text("Enter Your Email") },
        modifier = modifier,
//        onValueChange = { textfieldinput = it })
        onValueChange = { newvalue -> textfieldinput = newvalue },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = "Email"
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Cyan,
            unfocusedTextColor = Color.Gray,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.LightGray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            focusedLeadingIconColor = Color.Blue
        )
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextFieldExamplePreview() {
    TextFieldExample(modifier = Modifier.padding())
}