package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.repository

import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.RetrofitInstance.productApi
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.ProductResponse

class ProductRepository {
    private val api = productApi
    suspend fun getProducts(limit: Int, skip: Int): ProductResponse {
        return api.getProducts(limit, skip)
    }
}