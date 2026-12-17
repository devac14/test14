package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.ui

import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.sampledata.sampleProducts
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.viewmodel.ProductViewModel

@Composable
fun ProductScreen(viewModel: ProductViewModel = viewModel()) {

    val products by viewModel.products.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Remember the grid's scroll position
    val gridState = rememberLazyGridState()

    // Check whether the user is near the bottom
    val shouldLoadMore by remember {
        derivedStateOf {
            val lastVisibleItem = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1
            products.isNotEmpty() && lastVisibleItem >= products.size - 3
        }
    }

    // Request another page when needed
    LaunchedEffect(shouldLoadMore, isLoading) {
        if (shouldLoadMore && !isLoading) {
            viewModel.loadProducts()
        }
    }

   ProductContent(
        products = products,
        isLoading = isLoading,
        error = error,
        gridState = gridState
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProductScreenPreview() {
    ProductContent(
        products = sampleProducts,
        isLoading = false,
        error = null
    )
}