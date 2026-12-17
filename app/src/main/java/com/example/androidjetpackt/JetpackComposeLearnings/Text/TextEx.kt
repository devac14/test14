package com.example.androidjetpackt.JetpackComposeLearnings.Text

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp


@Composable
fun TextEx(textname: String, modifier: Modifier){
    Text(
        text = textname,
        textAlign = TextAlign.Center,
        color = Color.Blue,
        fontSize = 30.sp,
        fontWeight = FontWeight.Black,
        fontStyle = FontStyle.Italic,
        fontFamily = FontFamily.Cursive,
        maxLines = 2,
        softWrap = true,
        lineHeight = 30.sp,
        letterSpacing = 5.sp,
        onTextLayout = {result ->
            Log.d("TextLayout", "Size = ${result.size}")
        },
        modifier = modifier
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextExPreview(){
    TextEx("lf albvlabvl dlbdlbldbldbldbldldlbdbdldbld slbslbsblsbdlbld;abvlabv alblabglabvlbvl labvlblbvlalablv;aksvna;vnka labflavlkablkvbvlba", modifier = Modifier.padding())
}



