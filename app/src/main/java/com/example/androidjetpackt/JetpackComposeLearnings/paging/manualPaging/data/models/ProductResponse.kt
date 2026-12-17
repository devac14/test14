package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models

data class ProductResponse(
    val limit: Int,
    val products: List<com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Product>,
    val skip: Int,
    val total: Int
)