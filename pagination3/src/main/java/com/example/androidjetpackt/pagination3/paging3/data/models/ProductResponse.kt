package com.example.androidjetpackt.pagination3.paging3.data.models

data class ProductResponse(
    val limit: Int,
    val products: List<Product>,
    val skip: Int,
    val total: Int
)