package com.example.androidjetpackt.pagination3.paging3.presentation.ui

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.androidjetpackt.pagination3.paging3.presentation.viewmodel.ProductViewModel

@Composable
fun ProductScreen(
    viewModel: ProductViewModel = hiltViewModel()
) {
    val products = viewModel.products.collectAsLazyPagingItems()
    ProductContent(
        products = products
    )
}

