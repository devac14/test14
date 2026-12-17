package com.example.androidjetpackt.pagination3.paging3.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import coil.compose.AsyncImage
import com.example.androidjetpackt.pagination3.paging3.data.models.Product

@Composable
fun ProductContent(
    products: LazyPagingItems<Product>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Product",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                count = products.itemCount,
                key = products.itemKey { product -> product.id }
            ) { index ->

                val product = products[index]

                if (product != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(380.dp),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            AsyncImage(
                                model = product.thumbnail,
                                contentDescription = product.title ?: "Product image",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = product.title ?: "No title",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "Description: ${product.description}",
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                lineHeight = 18.sp,
                                fontSize = 14.sp
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "Price: ${product.price}",
                                fontSize = 14.sp
                            )

                            Text(
                                text = "Rating: ${product.rating}",
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            // Loading the next page
            if (products.loadState.append is LoadState.Loading) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }

        // Loading the first page
        if (products.loadState.refresh is LoadState.Loading) {
            CircularProgressIndicator()
        }

        // Error loading the first page
        val refreshState = products.loadState.refresh
        if (refreshState is LoadState.Error) {
            Text(
                text = "Error loading products: ${
                    refreshState.error.localizedMessage ?: "Unknown error"
                }"
            )
        }

        // Error loading the next page
        val appendState = products.loadState.append
        if (appendState is LoadState.Error) {
            Text(
                text = "Error loading more products: ${
                    appendState.error.localizedMessage ?: "Unknown error"
                }"
            )
        }
    }
}
