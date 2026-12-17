package com.example.androidjetpackt.JetpackComposeLearnings.ScaffoldExample

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.androidjetpackt.JetpackComposeLearnings.Card.CardExample

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopAppBarExample() },
        bottomBar = { BottomBarExample() },
        floatingActionButton = { FABExample() },

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
//            for (i in 0..9) {
//                item {
//                    CardExample()
//                }
//            }

            items(10){
                CardExample()
            }
        }
    }
}