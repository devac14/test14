package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models

data class Product(
    val availabilityStatus: String,
    val brand: String,
    val category: String,
    val description: String,
    val dimensions: com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Dimensions,
    val discountPercentage: Double,
    val id: Int,
    val images: List<String>,
    val meta: com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Meta,
    val minimumOrderQuantity: Int,
    val price: Double,
    val rating: Double,
    val returnPolicy: String,
    val reviews: List<com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Review>,
    val shippingInformation: String,
    val sku: String,
    val stock: Int,
    val tags: List<String>,
    val thumbnail: String,
    val title: String,
    val warrantyInformation: String,
    val weight: Int
)