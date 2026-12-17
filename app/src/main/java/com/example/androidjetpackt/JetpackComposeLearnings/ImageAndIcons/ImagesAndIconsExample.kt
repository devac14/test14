package com.example.androidjetpackt.JetpackComposeLearnings.ImageAndIcons

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidjetpackt.R

@Composable
fun ImagesAndIconsExample() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.abc),
            contentDescription = "image",
            modifier = Modifier
                .size(400.dp)
                .clip(shape = RoundedCornerShape(20.dp)),
            contentScale = ContentScale.FillBounds
        )
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add",
            tint = Color.White,
            modifier = Modifier
                .align(
                    Alignment.TopEnd
                )
                .size(60.dp)
                .clip(
                    shape = RoundedCornerShape(
                        topEnd = 20.dp,
                    )
                )
                .background(color = Color.Gray)
                .clickable(onClick = {})
                .padding(10.dp)
        )
        Text(
            "Men Are Brave : Batman",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Black,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(20.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ImagesAndIconsExamplePreview() {
    ImagesAndIconsExample()
}