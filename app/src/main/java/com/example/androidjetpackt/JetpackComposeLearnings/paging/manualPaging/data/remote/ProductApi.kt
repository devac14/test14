package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi{
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
    ) : com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.ProductResponse

}

