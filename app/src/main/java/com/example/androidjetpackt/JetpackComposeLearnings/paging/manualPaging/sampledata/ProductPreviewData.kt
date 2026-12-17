package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.sampledata

import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Dimensions
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Meta
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Product

val sampleProducts = listOf(Product(
        id = 1,
        title = "Essence Mascara",
        description = "Volumizing mascara for beautiful lashes.",
        category = "beauty",
        price = 12.99,
        discountPercentage = 10.0,
        rating = 4.5,
        stock = 50,
        brand = "Essence",
        thumbnail = "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp",
        images = emptyList(),
        availabilityStatus = "In Stock",
        dimensions = Dimensions(
            width = 10.0,
            height = 20.0,
            depth = 5.0
        ),
        meta = Meta(
            createdAt = "2026-01-01",
            updatedAt = "2026-01-01",
            barcode = "123456789",
            qrCode = "sample"
        ),
        minimumOrderQuantity = 1,
        returnPolicy = "30 days return policy",
        reviews = emptyList(),
        shippingInformation = "Ships in 2-3 business days",
        sku = "ESS-MAS-001",
        tags = listOf("beauty", "mascara"),
        warrantyInformation = "No warranty",
        weight = 1
    ),
Product(
        id = 2,
        title = "Eyeshadow Palette",
        description = "A colorful eyeshadow palette.",
        category = "beauty",
        price = 19.99,
        discountPercentage = 15.0,
        rating = 4.2,
        stock = 30,
        brand = "Glamour Beauty",
        thumbnail = "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/thumbnail.webp",
        images = emptyList(),
        availabilityStatus = "In Stock",
        dimensions = Dimensions(
            width = 10.0,
            height = 20.0,
            depth = 5.0
        ),
        meta = Meta(
            createdAt = "2026-01-01",
            updatedAt = "2026-01-01",
            barcode = "987654321",
            qrCode = "sample"
        ),
        minimumOrderQuantity = 1,
        returnPolicy = "30 days return policy",
        reviews = emptyList(),
        shippingInformation = "Ships in 2-3 business days",
        sku = "ESS-EYE-002",
        tags = listOf("beauty", "eyeshadow"),
        warrantyInformation = "No warranty",
        weight = 1
    )
)