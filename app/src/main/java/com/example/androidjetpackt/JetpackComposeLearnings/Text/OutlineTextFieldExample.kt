package com.example.androidjetpackt.JetpackComposeLearnings.Text

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Password
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidjetpackt.R

@Composable
fun OutlinedTextFieldExample(modifier: Modifier) {
    var textfieldPassword by remember { mutableStateOf("") }

    OutlinedTextField(
        value = textfieldPassword,
        onValueChange = { textfieldPassword = it },
        modifier = modifier,
        label = { Text(stringResource(R.string.enter_password_here)) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Password,
                contentDescription = stringResource(R.string.password)
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.Cyan,
            unfocusedTextColor = Color.Gray,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.LightGray,
            focusedLeadingIconColor = Color.Blue
        )
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun OutlinedTextFieldExamplePreview() {
    OutlinedTextFieldExample(modifier = Modifier)
}